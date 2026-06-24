package com.example.demo.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.BaseRequest;
import com.example.demo.model.BaseResponse;

@RestController
@RequestMapping("/Employee")
public class EmployeeController {

	
	@GetMapping("/getAll")
	public ResponseEntity<BaseResponse> getAllEmployeeDetails(@RequestBody  BaseRequest baseRequest){
		
		
		BaseResponse response = null;
		
		
		
		
		return new ResponseEntity<>(response,HttpStatus.OK);
		
		
		
	}
}
