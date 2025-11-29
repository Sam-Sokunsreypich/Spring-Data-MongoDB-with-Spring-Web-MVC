package co.istad.itpmongodb.sevice;

import co.istad.itpmongodb.dto.CreateUserRequest;
import co.istad.itpmongodb.dto.UpdateUserRequest;
import co.istad.itpmongodb.dto.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> findAll();
    UserResponse findById(String id);
    void deleteById(String id);
    UserResponse updateById(String id, UpdateUserRequest user);
    UserResponse createUser(CreateUserRequest user);
}
