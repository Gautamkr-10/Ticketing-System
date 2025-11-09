package com.TicketingSystem.service;

import java.util.List;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.TicketingSystem.entity.Role;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.repository.UserRepository;
import com.TicketingSystem.serviceinterface.UserService;

@Service
public class UserServiceImpl implements UserService{
	private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserServiceImpl(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Override
    public User create(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        if (user.getRole() == null) user.setRole(Role.ROLE_USER);
        return repo.save(user);
    }

    @Override
    public User findById(int id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override 
    public List<User> findAll() { return repo.findAll(); }
    @Override 
    public void delete(int id) { repo.deleteById(id); }

    @Override
    public User updateRole(int id, String roleName) {
        User u = findById(id);
        u.setRole(Role.valueOf(roleName));
        return repo.save(u);
    }

    @Override
    public User findByUsername(String username) {
        return repo.findByUsername(username).orElse(null);
    }

}
