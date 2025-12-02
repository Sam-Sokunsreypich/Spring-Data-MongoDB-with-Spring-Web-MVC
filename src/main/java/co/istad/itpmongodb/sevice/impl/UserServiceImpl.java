package co.istad.itpmongodb.sevice.impl;

import co.istad.itpmongodb.domain.User;
import co.istad.itpmongodb.dto.CreateUserRequest;
import co.istad.itpmongodb.dto.FilterDto;
import co.istad.itpmongodb.dto.UpdateUserRequest;
import co.istad.itpmongodb.dto.UserResponse;
import co.istad.itpmongodb.exception.RestException;
import co.istad.itpmongodb.filter.FilteringFactory;
import co.istad.itpmongodb.mapper.UserMapper;
import co.istad.itpmongodb.repository.UserRepository;
import co.istad.itpmongodb.sevice.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> filterUsers(FilterDto filter, Integer page, Integer size) {

        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sortByName);

        Page<User> filteredUsers = userRepository.findAllWithFilter(User.class,
                FilteringFactory.parseFromParams(filter.filter(),User.class),pageable);

       return filteredUsers.map(userMapper::fromUser);

    }

    @Override
    public Page<UserResponse> findAll(Integer page, Integer size) {

        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sortByName);

        Page<User> users= userRepository.findAll(pageable);
        return users.map(userMapper::fromUser);
    }

    @Override
    public UserResponse findById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));

        return userMapper.fromUser(user);
    }

    @Override
    public void deleteById(String id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        userRepository.delete(user);
    }

    @Override
    public UserResponse updateById(String id, UpdateUserRequest updateUserRequest) {

        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        userMapper.toUserPartially(updateUserRequest,user);
        return userMapper.fromUser(user);
    }

    @Override
    public UserResponse createUser(CreateUserRequest createUserRequest) {

        if(userRepository.existsUserByEmail(createUserRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");
        }

        if(userRepository.existsUserByUsername(createUserRequest.username())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Username already exists");
        }

        User user = new User();
        user.setEmail(createUserRequest.email());
        user.setUsername(createUserRequest.username());
        user.setName(createUserRequest.name());
        user.setPassword(createUserRequest.password());
        userRepository.save(user);
        return userMapper.fromUser(user);
    }


}
