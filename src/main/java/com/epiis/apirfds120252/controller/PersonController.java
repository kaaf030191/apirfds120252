package com.epiis.apirfds120252.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "person")
public class PersonController {
	@GetMapping(path = "getall")
	public String getAll() {
		return "Hola mundo cruel!!!";
	}
}