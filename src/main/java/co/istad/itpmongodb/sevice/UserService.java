package co.istad.itpmongodb.sevice;

import co.istad.itpmongodb.dto.CreateUserRequest;
import co.istad.itpmongodb.dto.FilterDto;
import co.istad.itpmongodb.dto.UpdateUserRequest;
import co.istad.itpmongodb.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    Page<UserResponse> filterUsers(FilterDto filter, Integer page, Integer size);
    Page<UserResponse> findAll(Integer page, Integer size);
    UserResponse findById(String id);
    void deleteById(String id);
    UserResponse updateById(String id, UpdateUserRequest user);
    UserResponse createUser(CreateUserRequest user);
}
