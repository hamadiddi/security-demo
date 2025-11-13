package com.hamadiddi.securitydemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hamadiddi.securitydemo.model.UserPrincipal;
import com.hamadiddi.securitydemo.model.Users;
import com.hamadiddi.securitydemo.repo.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user = userRepo.findByUsername(username);

        if (user == null) {
            System.out.println("Users not found in the database");
            throw new UsernameNotFoundException("User not found!");
        }
        
        return new UserPrincipal(user);
    }

}
