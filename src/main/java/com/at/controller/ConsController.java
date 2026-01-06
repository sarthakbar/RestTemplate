package com.at.controller;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.at.dto.Credentials;

@RestController
public class ConsController {
	
	@Autowired
	RestTemplate restTemplate;
	
	@PostMapping("/result")
	public String result(@RequestBody Credentials cred)
	{
		
		String url="http://localhost:9090/hi";
		
		String auth= cred.getUserName() +":" +cred.getPassword();
		
		String b= Base64.getEncoder().encodeToString(auth.getBytes());
		
		HttpHeaders headers= new HttpHeaders();
		headers.set("Authorization", "Basic " +b );
		
		HttpEntity<String> entity=new HttpEntity(headers);
		
		ResponseEntity<String> response= restTemplate.exchange(
				                      url,
				                      HttpMethod.GET,
				                      entity,
				                      String.class
				                      );
		return response.getBody();
	}

}
