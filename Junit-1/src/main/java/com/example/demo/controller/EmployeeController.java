package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employees;
import com.example.demo.service.EmpService;


@RestController
public class EmployeeController {


	@Autowired
	EmpService service;

	@PostMapping("/save")
	public ResponseEntity saveEmp(@RequestBody Employees e) {

		try {
			service.saveData(e);
			return new ResponseEntity("save emp", HttpStatus.OK);

		} catch (RuntimeException r) {
			return new ResponseEntity(r.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}

	
}
