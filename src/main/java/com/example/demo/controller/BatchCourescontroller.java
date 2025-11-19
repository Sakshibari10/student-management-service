package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.BatchCoureMagDto;
import com.example.demo.Servies.BatchCouresServies;

@RestController
public class BatchCourescontroller {

	@Autowired
	BatchCouresServies batchCouresServies;
	
	@PostMapping("/batchAdd")
	public String addBatch(@RequestBody BatchCoureMagDto dto)
	{
		batchCouresServies.saveBatchCouredata(dto);
	return"data add" ;	
	}
}
