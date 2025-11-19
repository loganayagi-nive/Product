package com.UseProduct.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class UseProcontroller {
	@Autowired
	RestTemplate rt;
	
	@GetMapping(value="getAllPro")
	public List<PojoProduct> getAllPro()
	{
		String url1="http://localhost:8082/getData";
		String url2="http://localhost:8083/getTax/";
		List<PojoProduct> x=rt.exchange(url1,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoProduct>>() {}).getBody();
		x.forEach(a->{
			int b=rt.exchange(url2+a.getHsncode(),HttpMethod.GET,null,Integer.class).getBody();
			a.setPrice(a.getPrice()+a.getPrice()*b/100);
		});
		return x;
	}

}
