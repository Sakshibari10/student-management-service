package com.example.demo.Servies;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.BatchCoureMagDto;
import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Coures;
import com.example.demo.repo.BatchRepo;
import com.example.demo.repo.CouresRepo;

@Service
public class BatchCouresServiesimp  implements BatchCouresServies {

	@Autowired
	BatchRepo batchRepo;
	
	@Autowired
	CouresRepo CouresRepo;
	
	@Override
	public void saveBatchCouredata(BatchCoureMagDto dto) {
		
		Batch batch=new Batch();
		batch.setB_Id(dto.getB_Time());
		List<Coures> lcoures =dto.getListCoures();
		
		for (Coures coures : lcoures) {
			coures.setBatch(batch);
		}
		
		batch.setListCoures(lcoures);
		batchRepo.save(batch);
	}

	@Override
	public Batch getBatch(int b_Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Coures> addCoures(Coures coures) {
		// TODO Auto-generated method stub
		return null;
	}

	
	
	
}
