package com.example.workspaceapi.workSpaceApi.service.workspaceimpl;

import com.example.workspaceapi.workSpaceApi.model.UserModel;
import com.example.workspaceapi.workSpaceApi.repo.RoleRepo;
import com.example.workspaceapi.workSpaceApi.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceimpl implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleRepo roleRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel userModel = userRepo.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User not found with given username: " + username));
        /*List<SimpleGrantedAuthority> authorityList = userModel.getRoleModel().stream().map(role -> new SimpleGrantedAuthority(role.getRole())).collect(Collectors.toList());*/
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + userModel.getRoleModel().getRole());
        return new User(userModel.getEmail(), userModel.getPassword(), List.of(authority));
    }
}
