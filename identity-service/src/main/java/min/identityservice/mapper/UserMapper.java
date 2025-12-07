package min.identityservice.mapper;

import min.identityservice.dto.request.UserCreationRequest;
import min.identityservice.dto.request.UserUpdateRequest;
import min.identityservice.dto.response.UserResponse;
import min.identityservice.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest userCreationRequest) ;
    User toUser(UserUpdateRequest userUpdateRequest) ;
    UserResponse toUserResponse(User user);
}
