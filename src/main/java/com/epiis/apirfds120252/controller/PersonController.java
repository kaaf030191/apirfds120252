package com.epiis.apirfds120252.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.epiis.apirfds120252.requestobject.RequestPersonInsert;
import com.epiis.apirfds120252.responseobject.ResponsePersonGetAll;

@RestController
@RequestMapping(path = "person")
public class PersonController {
	@PostMapping(path = "insert", consumes = "multipart/form-data")
	public String insert(@ModelAttribute RequestPersonInsert request) {
		return request.getFirstName() + " " + request.getSurName();
	}

	@GetMapping(path = "getall")
	public ResponseEntity<ResponsePersonGetAll> getAll() {
		ResponsePersonGetAll responsePersonGetAll = new ResponsePersonGetAll();

		responsePersonGetAll.setWelcome("Hola mundo cruel!!!");

		return new ResponseEntity<>(responsePersonGetAll, HttpStatus.OK);
	}
}