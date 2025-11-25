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
import com.epiis.apirfds120252.responseobject.ResponsePersonInsert;

@RestController
@RequestMapping(path = "person")
public class PersonController {
	@PostMapping(path = "insert", consumes = "multipart/form-data")
	public ResponseEntity<ResponsePersonInsert> insert(@ModelAttribute RequestPersonInsert request) {
		ResponsePersonInsert response = new ResponsePersonInsert();

		response.setFullName(request.getFirstName() + " " + request.getSurName());

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping(path = "getall")
	public ResponseEntity<ResponsePersonGetAll> getAll() {
		ResponsePersonGetAll response = new ResponsePersonGetAll();

		response.setWelcome("Hola mundo cruel!!!");

		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}