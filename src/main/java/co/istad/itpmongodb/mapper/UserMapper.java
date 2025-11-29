package co.istad.itpmongodb.mapper;

import co.istad.itpmongodb.domain.User;
import co.istad.itpmongodb.dto.UpdateUserRequest;
import co.istad.itpmongodb.dto.UserResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse fromUser (User user);
    User toUser (UserResponse userResponse);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUserPartially (UpdateUserRequest updateUserRequest, @MappingTarget User user);
}
