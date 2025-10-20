package com.spring_mvc.quiz_app.service;

import com.spring_mvc.quiz_app.model.User;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizUserDetailsService implements UserDetailsService {
    private Map<String, User> users = new HashMap<>();

    public QuizUserDetailsService() {
        users.put("admin", new User("admin", "admin@example.com", "{noop}admin123", "ADMIN"));
        users.put("user", new User("user", "user@example.com", "{noop}user123", "USER"));
    }

    public void registerUser(String username, String email, String password, String role) {
        users.put(username, new User(username, email, "{noop}" + password, role.toUpperCase()));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = users.get(username);
        if (user == null) throw new UsernameNotFoundException("User not found");

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }
}
    

