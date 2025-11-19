package com.example.demo.Servies;

import com.example.demo.Dto.BatchCoureMagDto;
import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Coures;

public interface BatchCouresServies {

	
public	void saveBatchCouredata(BatchCoureMagDto dto);
	
	Batch getBatch(int b_Id);
	
	java.util.List<Coures> addCoures(Coures coures);
}
