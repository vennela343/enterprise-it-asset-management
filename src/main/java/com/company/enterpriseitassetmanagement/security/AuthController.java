package com.company.enterpriseitassetmanagement.security;

import com.company.enterpriseitassetmanagement.user.User;
import com.company.enterpriseitassetmanagement.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public String login(@RequestBody User loginUser) {

        User user = userService.getUser(loginUser.getUsername());

        if (user == null) {
            return "User not found";
        }

        if (!passwordEncoder.matches(loginUser.getPassword(), user.getPassword())) {
            return "Invalid password";
        }

        return jwtService.generateToken(user.getUsername());
    }
}