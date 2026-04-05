package com.proyecto.service;

import com.proyecto.model.Role;
import com.proyecto.model.User;
import com.proyecto.repository.RoleRepository;
import com.proyecto.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    public User save(User user){
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));

        Role userRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(()->{
                    Role newRole = new Role();
                    newRole.setName("ROLE_ADMIN");
                    return roleRepository.save(newRole);
                });
        user.getRoles().add(userRole);
        return this.userRepository.save(user);
    }
}
