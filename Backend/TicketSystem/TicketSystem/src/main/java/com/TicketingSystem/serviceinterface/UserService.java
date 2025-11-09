package com.TicketingSystem.serviceinterface;

import java.util.List;



import com.TicketingSystem.entity.User;

public interface UserService {
	 User create(User user);
	    User findById(int id);
	    List<User> findAll();
	    void delete(int id);
	    User updateRole(int id, String roleName);
	    User findByUsername(String username);

}
