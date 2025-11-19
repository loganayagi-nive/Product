package com.Product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Product.Entity.ProEntity;
import com.Product.service.Proservice;




@RestController
public class Procontroller {
	
		@Autowired
		Proservice es;
		
		@PostMapping(value="postData")
		public String postData(@RequestBody List<ProEntity> e) {
			
		return es.postData(e);
		}
		@GetMapping(value="getData")
		public List<ProEntity> getData1() {
			
			return es.getData();
		}

}
