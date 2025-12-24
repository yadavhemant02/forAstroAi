package com.astrobhartai.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GenerateDocController {

	@GetMapping("/getData")
	public ResponseEntity<Object> getData() {
		return new ResponseEntity<>("hi", HttpStatus.OK);
	}
}
