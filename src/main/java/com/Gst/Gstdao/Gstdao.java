package com.Gst.Gstdao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Gst.GstEntity.GstEntity;
import com.Gst.GstRepository.GstRepository;



@Repository
public class Gstdao {
	@Autowired
	GstRepository er;
	
	public String postData(List<GstEntity> e){
	er.saveAll(e);
	
	return "Saved successfully";
	}
	public List<GstEntity>getData()
	{
		List<GstEntity>e=er.findAll();
		return e;
	}
	public Integer getTax(Integer a)
	{
		return er.getTax(a);
	}

}
