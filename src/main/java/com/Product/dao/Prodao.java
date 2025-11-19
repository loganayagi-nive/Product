package com.Product.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Product.Entity.ProEntity;
import com.Product.Repository.ProRepository;




@Repository
public class Prodao {
	@Autowired
	ProRepository er;
	public String postData(List<ProEntity> e){
	er.saveAll(e);
	return "Saved successfully";
	}
	public List<ProEntity>getData()
	{
		List<ProEntity>e=er.findAll();
		return e;
	}

}
