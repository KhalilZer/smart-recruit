package com.jobipro.smartrecruitbe.auth;

import com.jobipro.smartrecruitbe.auth.dtos.LoginRequestDto;
import com.jobipro.smartrecruitbe.auth.dtos.RegisterRequestDto;
import com.jobipro.smartrecruitbe.auth.dtos.ResponseAuth;
import com.jobipro.smartrecruitbe.auth.dtos.UserDto;
import com.jobipro.smartrecruitbe.security.CustomUserDetails;
import com.jobipro.smartrecruitbe.security.JwtService;
import com.jobipro.smartrecruitbe.shared.ResourcesAlreadyExists;
import com.jobipro.smartrecruitbe.user.UserEntity;
import com.jobipro.smartrecruitbe.user.UserEnum;
import com.jobipro.smartrecruitbe.user.UserRepo;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthService {
    private final UserRepo userRepo;
    private final  PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final List<UserEnum> notAllowed = List.of(UserEnum.ADMIN);

    public AuthService(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager){
       this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public ResponseAuth register(RegisterRequestDto registerRequestDto){
        if (notAllowed.contains(registerRequestDto.userType())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User type not allowed for registration");
        }

        if(userRepo.existsByEmail(registerRequestDto.email())){
            throw new ResourcesAlreadyExists("User Already exists");
        }
        String encodePassword=passwordEncoder.encode(registerRequestDto.password());
        UserEntity user  = new UserEntity();
        user.setEmail(registerRequestDto.email());
        user.setFullName(registerRequestDto.fullName());
        user.setPassword(encodePassword);
        user.setUserType(registerRequestDto.userType());
        userRepo.save(user);
        // generate Token
        String token =jwtService.generateToken(user);


        return new ResponseAuth(new UserDto(user.getFullName(),user.getEmail()),token);
    }

    public ResponseAuth login(LoginRequestDto loginRequestDto){
        Authentication authentication= authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.email(),loginRequestDto.password())
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        assert userDetails != null;
        String token = jwtService.generateToken(userDetails.getUser());

        UserDto userDto=new UserDto(userDetails.getUser().getFullName(),userDetails.getUser().getEmail());
        return new ResponseAuth(userDto,token);

    }
}
