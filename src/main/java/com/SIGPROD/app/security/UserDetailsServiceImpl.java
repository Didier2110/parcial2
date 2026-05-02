package com.SIGPROD.app.security;

import com.SIGPROD.app.model.User;
import com.SIGPROD.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Autowired
    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByCorreo(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        if (!user.isActivo()) {
            throw new UsernameNotFoundException("Usuario desactivado: " + email);
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getCorreo())
                .password(user.getPasswordHash())
                .roles(user.getRol().name())
                .build();
    }
}
