package dreamdev.moniepoint.controllers;

import dreamdev.moniepoint.dtos.requests.UserRegistrationRequest;
import dreamdev.moniepoint.dtos.responses.ApiResponse;
import dreamdev.moniepoint.exceptions.UserManagementAppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import dreamdev.moniepoint.services.UserService;

/**
 * This class is responsible for handling all user related requests
 * 1. Registering a user
 * 2. Logging in a user
 * 3. Logging out a user
 <a href="https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Methods">...</a>
 This explains the HTTP methods used in this class:
 1. @PostMapping: This is used to create a new resource. In this case, it is used to register a new user.
 The @RequestBody annotation is used to bind the request body to the UserRegistrationRequest object.
 2. @PatchMapping: This is used to update an existing resource. In this case, it is used to log in and log out a user.
 The @PathVariable annotation is used to bind the path variable to the method parameter.
 * */
@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public ResponseEntity<?> register(@RequestBody UserRegistrationRequest userRegistrationRequest){
            try{
            return new ResponseEntity<>(new ApiResponse(true, userService.register(userRegistrationRequest)), HttpStatus.CREATED);
        }catch (UserManagementAppException e){
                return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
            }
    }
//we only placed the email and password in the path variable because we want to keep the login endpoint simple and easy to use. We can also use the request body to pass the email and password, but it is not necessary in this case. The @PathVariable annotation is used to bind the path variable to the method parameter.
// This allows us to easily access the email and password in the method without having to parse the request body. Please avoid this in production systems
    @PatchMapping("/user/{email}/{password}")
    public ResponseEntity<?> login(@PathVariable String email,@PathVariable String password){
        try{
            return new ResponseEntity<>(new ApiResponse(true, userService.login(email, password)), HttpStatus.CREATED);
        }catch (UserManagementAppException e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PatchMapping("/user/{email}")
    public ResponseEntity<?> logout(@PathVariable String email){
        try{
            return new ResponseEntity<>(new ApiResponse(true, userService.logout(email)), HttpStatus.CREATED);
        }catch (UserManagementAppException e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
