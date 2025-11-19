package com.Product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Product.Entity.ProEntity;
import com.Product.dao.Prodao;




@Service
public class Proservice {
	@Autowired
	Prodao ed;
	public String postData(List<ProEntity> e) {
	return ed.postData(e);
	}
	public List<ProEntity> getData()
	{
		return ed.getData();
	}

}
