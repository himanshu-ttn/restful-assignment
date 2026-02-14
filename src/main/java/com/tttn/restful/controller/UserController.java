package com.tttn.restful.controller;

import com.tttn.restful.model.User;
import com.tttn.restful.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Tag(name = "User API", description = "APIs for managing users in the system")
public class UserController {

    @Autowired
    private UserService userService;

    @Operation(
            summary = "Get user details",
            description = "Fetches the details of the user using unique ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User found successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    }
    )
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getById(id);
    }

    @Operation(
            summary = "Save user details",
            description = "Creates and stores a new user in the system"
    )
    @ApiResponse(responseCode = "200", description = "User saved successfully")
    @PostMapping
    public User save(@RequestBody User user) {
        return userService.save(user);
    }


    @Operation(
            summary = "Delete user",
            description = "Deletes a user from the system using their ID"
    )
    @ApiResponse(responseCode = "200", description = "User deleted successfully")
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return "User deleted successfully";
    }

}
