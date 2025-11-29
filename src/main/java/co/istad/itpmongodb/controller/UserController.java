package co.istad.itpmongodb.controller;

import co.istad.itpmongodb.dto.CreateUserRequest;
import co.istad.itpmongodb.dto.UpdateUserRequest;
import co.istad.itpmongodb.dto.UserResponse;
import co.istad.itpmongodb.repository.UserRepository;
import co.istad.itpmongodb.domain.User;
import co.istad.itpmongodb.sevice.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponse> getUsers() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable String id) {
        return userService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable String id) {
        userService.deleteById(id);
    }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest user) {
        return userService.createUser(user);
    }

    @PatchMapping("/{id}")
    public UserResponse updateById(@PathVariable String id, @RequestBody UpdateUserRequest user) {
        return userService.updateById(id, user);
    }

}
