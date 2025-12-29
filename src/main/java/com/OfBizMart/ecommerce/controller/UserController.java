package com.OfBizMart.ecommerce.controller;
import org.springframework.web.bind.annotation.*;
import com.OfBizMart.ecommerce.dto.*;
import com.OfBizMart.ecommerce.service.UserService;
@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;
        public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping
       public GetUserDTO createUser(@RequestBody CreateUserDTO dto) {
        return userService.createUser(dto);
    }
    @PutMapping("/{id}")
       public GetUserDTO updateUser(@PathVariable Long id, @RequestBody UpdateUserDTO dto) {
        return userService.updateUser(id, dto);
    }
    @GetMapping("/{id}")
         public GetUserDTO getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
