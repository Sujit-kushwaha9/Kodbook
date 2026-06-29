package com.kodBook.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.kodBook.Services.UserService;

@Controller
public class UserController {

	@Autowired
	UserService service;
}
