package com.unoplus.www.WiseInvestment.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class LoginController {
    // @Autowired
    // private UserService userService;

    // @PostMapping("/login")
    // public User login(@RequestParam String userName, @RequestParam String userPassword) {
    //     User user = userService.login(userName, userPassword);
    //     if(user == null) {
    //         throw new RuntimeException("Invalid username or password");
    //     }
    //     return user;
    // }

    // @PostMapping("/register")
    // public User register(@RequestBody CreateUserDTO user) {
    //     return userService.createUser(user);
    // }
}