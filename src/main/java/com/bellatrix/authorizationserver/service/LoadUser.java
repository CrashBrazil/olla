package com.bellatrix.authorizationserver.service;

import com.bellatrix.authorizationserver.entity.SecurityUser;
import com.bellatrix.resourceserver.entity.User;
import com.bellatrix.resourceserver.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class LoadUser implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String Email) throws UsernameNotFoundException {
        Optional<User> user = userRepository.findByEmail(Email);

        return user.map(SecurityUser::new)
                .orElseThrow(RuntimeException::new);
    }
}
