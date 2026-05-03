package cyb.edu.springsecurity.baseapplication.service;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import cyb.edu.springsecurity.baseapplication.entity.User;
import cyb.edu.springsecurity.baseapplication.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        System.out.println("🔥 Loading user: " + user.getUsername());
        System.out.println("Password match: " +
                new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder()
                        .matches("123456", user.getPassword()));
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(), // BCrypt encoded password
                user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority(role.getName()))
                        // ROLE_ADMIN, ROLE_USER
                        .collect(Collectors.toList()));

    }

}