package com.Gst.Gstcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Gst.GstEntity.GstEntity;
import com.Gst.Gstservice.Gstservice;



@RestController
public class Gstcontroller {
	@Autowired
	Gstservice es;
	
	@PostMapping(value="postData")
	public String postData(@RequestBody List<GstEntity> e) {
		
	return es.postData(e);
	}
	@GetMapping(value="getData")
	public List<GstEntity> getData() {
		
		return es.getData();
	}
	@GetMapping(value="getTax/{a}")
	public Integer getTax(@PathVariable Integer a)
	
	{
		return es.getTax(a);
	}

}
