package com.Gst.GstRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Gst.GstEntity.GstEntity;



public interface GstRepository extends JpaRepository<GstEntity,Integer> {
	@Query(value="SELECT tax_percentage from gstdb.gstdetails where hsncode=?1",nativeQuery=true)
	Integer getTax(Integer a);

}
