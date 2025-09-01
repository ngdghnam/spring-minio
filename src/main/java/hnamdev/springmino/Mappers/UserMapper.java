package hnamdev.springmino.Mappers;

import hnamdev.springmino.Entities.User;
import hnamdev.springmino.Requests.UserCreationRequest;
import hnamdev.springmino.Responses.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toUserResponse(User user);
    User toUser(UserCreationRequest request);
}
