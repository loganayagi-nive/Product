package com.Gst.Gstservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Gst.GstEntity.GstEntity;
import com.Gst.Gstdao.Gstdao;



@Service
public class Gstservice {
	@Autowired
	Gstdao ed;
	public String postData(List<GstEntity> e) {
	return ed.postData(e);
	}
	public List<GstEntity> getData()
	{
		return ed.getData();
	}
	public Integer getTax(Integer a)
	{
		return ed.getTax(a);
	}

}
