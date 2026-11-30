package com.jobipro.smartrecruitbe.security;

import com.jobipro.smartrecruitbe.user.UserEntity;
import com.jobipro.smartrecruitbe.user.UserEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class CustomUserDetails implements UserDetails {

   private final UserEntity user;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getUserType().name())

        );
    }

    @Override
    public @Nullable String getPassword() {
      return user.getPassword();
    }

    @Override
    public String getUsername() {
       return user.getEmail();
    }
}
