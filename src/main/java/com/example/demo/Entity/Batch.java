package com.example.demo.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Batch {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int b_Id;
	private String b_Stratingdate;
	
	
	@OneToMany(mappedBy = "batch", cascade = CascadeType.ALL)
	private List<Coures> listCoures;


	public int getB_Id() {
		return b_Id;
	}

	public void setB_Id(int b_Id) {
		this.b_Id = b_Id;
	}

	

	public String getB_Stratingdate() {
		return b_Stratingdate;
	}

	public void setB_Stratingdate(String b_Stratingdate) {
		this.b_Stratingdate = b_Stratingdate;
	}

	
	public List<Coures> getListCoures() {
		return listCoures;
	}

	public void setListCoures(List<Coures> listCoures) {
		this.listCoures = listCoures;
	}
	
	
	
	
}
