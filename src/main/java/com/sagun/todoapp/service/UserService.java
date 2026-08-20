package com.sagun.todoapp.service;

import com.sagun.todoapp.dto.UserPasswordChangeDto;
import com.sagun.todoapp.dto.UserLoginRequestDto;
import com.sagun.todoapp.entity.User;
import com.sagun.todoapp.repository.UserRepository;
import com.sagun.todoapp.utils.PasswordValidator;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder){
        this.repository = repository;
        this.passwordEncoder=passwordEncoder;
    }

    public User addUser(UserLoginRequestDto requestDto){
        if(requestDto!=null){
            User user = new User();
            user.setUsername(requestDto.username());
            user.setEmail(requestDto.email());
            if(PasswordValidator.isStrong(requestDto.password())){
                user.setPassword(passwordEncoder.encode(requestDto.password()));
            }
            return repository.save(user);
        }
        throw new RuntimeException("Argument missing");
    }

    public User getUser(String username){
        if(username!=null){
            return repository.findByUsername(username).orElseThrow(()->new EntityNotFoundException("User not found with id "+username));
        }
        throw new IllegalArgumentException("User Id cannot be null");
    }

    @Transactional
    public String changePassword(UserPasswordChangeDto requestDto){
        if(requestDto==null){
            throw new IllegalArgumentException("Password change request is required");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication==null || !authentication.isAuthenticated()){
            throw new RuntimeException("User is not authenticated");
        }
        if(!(authentication.getPrincipal() instanceof  UserDetails userDetails)){
            throw new RuntimeException("Invalid authentication principal");
        }

        String username = userDetails.getUsername();
        User user = repository.findByUsername(username).orElseThrow(() -> new EntityNotFoundException("User not found"));
        if(!passwordEncoder.matches(requestDto.currentPassword(),user.getPassword())){
            throw new IllegalArgumentException("Current password is incorrect");
        }

        if(!PasswordValidator.isStrong(requestDto.newPassword())){
            throw new IllegalArgumentException("New password does not meet the  requirements");
        }
        user.setPassword(passwordEncoder.encode(requestDto.newPassword()));
        return "Successfully changed the password";

    }

    public boolean isValidCredentials(UserLoginRequestDto requestDto){
        if(requestDto!=null){
            User user = repository.findByUsername(requestDto.username()).orElseThrow(() -> new EntityNotFoundException("User not found"));
            boolean matches = passwordEncoder.matches(requestDto.password(), user.getPassword());
            boolean equals = requestDto.email().equals(user.getEmail());
            if(matches && equals){
                return true;
            }
            return false;
        }
        return false;

    }

}
