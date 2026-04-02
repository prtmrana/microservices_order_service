package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.feignClients.UserFeignClient;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private UserFeignClient userFeignClient;

	@GetMapping("/{id}")
	public String getOrder(@PathVariable int id) {

		String user = userFeignClient.getUser(id);

		return "Order for : " + user;
	}

}
