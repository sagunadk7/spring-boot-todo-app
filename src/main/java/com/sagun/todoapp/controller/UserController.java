package com.sagun.todoapp.controller;

import com.sagun.todoapp.dto.UserLoginResponseDto;
import com.sagun.todoapp.dto.UserPasswordChangeDto;
import com.sagun.todoapp.dto.UserRegisterResponseDto;
import com.sagun.todoapp.dto.UserLoginRequestDto;
import com.sagun.todoapp.entity.User;
import com.sagun.todoapp.service.UserService;
import com.sagun.todoapp.utils.JwtUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    public UserController(UserService service,JwtUtils jwtUtils){
        this.userService=service;
        this.jwtUtils=jwtUtils;
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@RequestBody UserLoginRequestDto requestDto){
        User user = userService.addUser(requestDto);
        return ResponseEntity.ok(new UserRegisterResponseDto(user.getUsername(), user.getEmail(), user.getCreatedAt()));
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDto> login(@RequestBody UserLoginRequestDto requestDto){
        if(userService.isValidCredentials(requestDto)){
            String token = jwtUtils.generateJwt(requestDto.username());
            return ResponseEntity.ok(new UserLoginResponseDto(requestDto.username(),requestDto.email(),token));
        }
        throw new RuntimeException("Invalid Credential");
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestBody UserPasswordChangeDto userPasswordChangeDto){
        return userService.changePassword(userPasswordChangeDto);
    }

}