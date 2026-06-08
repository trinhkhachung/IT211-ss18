package com.re.session18.security.pricical;

import com.re.session18.model.entity.User;
import com.re.session18.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User users = userRepository.findByEmail(email).orElseThrow(() -> new NoSuchElementException("Không tồn tại tại khoản: " + email));

        List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(users.getRoles()));

        return CustomUserDetails.builder()
                .username(users.getUsername())
                .password(users.getPassword())
                .email(users.getEmail())
                .phone(users.getPhone())
                .authorities(authorities)
                .build();
    }
}