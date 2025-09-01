package hnamdev.springmino.Controllers;

import hnamdev.springmino.Entities.User;
import hnamdev.springmino.Requests.UserCreationRequest;
import hnamdev.springmino.Responses.UserResponse;
import hnamdev.springmino.Services.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/user")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {

    final UserService userService;

    @GetMapping()
    String helloWorld() {
        return "Hello World";
    }

    @PostMapping("/create")
    UserResponse createUser(@RequestBody UserCreationRequest request) {
        return userService.create(request);
    }

    @GetMapping("/{id}")
    UserResponse getUserDetail(@PathVariable String id) {
        return userService.getUserDetail(id);
    }
}
