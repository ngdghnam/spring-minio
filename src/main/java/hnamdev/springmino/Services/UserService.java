package hnamdev.springmino.Services;

import hnamdev.springmino.Entities.User;
import hnamdev.springmino.Repositories.Users;
import hnamdev.springmino.Requests.UserCreationRequest;
import hnamdev.springmino.Responses.UserResponse;
import hnamdev.springmino.Util.MinioUtil;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
    Users userRepo;
    MinioUtil minoUtil;

    public UserResponse create(UserCreationRequest request) {
        // Create User entity from request
        User user = User.builder()
                .username(request.getUsername())
                .password(request.getPassword()) // Should be hashed before saving
                .avatar(request.getAvatar())
                .build();

        // Save to database
        User savedUser = userRepo.save(user);

        return UserResponse.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .password(savedUser.getPassword())
                .avatar(savedUser.getAvatar())
                .build();
    }

    public UserResponse getUserDetail(String id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password(user.getPassword()) // Still need to remove this field!
                .avatar(user.getAvatar())
                .build();
    }
}
