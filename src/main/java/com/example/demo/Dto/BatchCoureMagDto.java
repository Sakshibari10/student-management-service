package com.example.demo.Dto;

import java.util.List;

import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Coures;

public class BatchCoureMagDto {

	private int b_Time;
	private String cName;
	private String ctype;
	private List<Coures> listCoures;
	private Batch batch;
	public List<Coures> getListCoures() {
		return listCoures;
	}
	public void setListCoures(List<Coures> listCoures) {
		this.listCoures = listCoures;
	}
	public Batch getBatch() {
		return batch;
	}
	public void setBatch(Batch batch) {
		this.batch = batch;
	}
	public int getB_Time() {
		return b_Time;
	}
	public void setB_Time(int b_Time) {
		this.b_Time = b_Time;
	}
	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}
	public String getCtype() {
		return ctype;
	}
	public void setCtype(String ctype) {
		this.ctype = ctype;
	}
	
	
}
