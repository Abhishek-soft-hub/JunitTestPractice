package com.example.demo.service;

import java.util.List;


import com.example.demo.entity.Employees;

public interface EmpService {
	
	public String saveData(Employees s);
	public void deleteData(int id);
	public Employees getData(int id );
	public List<Employees> getAll();

}
