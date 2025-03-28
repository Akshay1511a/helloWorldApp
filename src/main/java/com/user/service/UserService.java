package com.user.service;

import java.util.List;


import com.user.entity.User;

public interface UserService {

	User create(User hotel);
	
	List<User> getAll();
	
	User get(String id);

	User update(User user);

}
