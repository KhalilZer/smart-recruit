package com.jobipro.smartrecruitbe.security;

import com.jobipro.smartrecruitbe.user.UserEntity;
import com.jobipro.smartrecruitbe.user.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        UserEntity user = userRepo.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("user not found"));
       return new CustomUserDetails(user);
    }
}
