package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employees;
import com.example.demo.repo.EmployeeRepository;
@Service
public class EmpServiceImpl implements EmpService {
	@Autowired
	EmployeeRepository repo;

	public boolean validate(Employees e) {
		if (e.getName() == null) {
			throw new RuntimeException("name should not null ....");
		}
		if (e.getName().length() > 1) {
			return true;
		}
		return false;

	}

	@Override
	public String saveData(Employees s) {
		repo.save(s);
		System.out.println(s.getName());
		return "save";

	}

	@Override
	public void deleteData(int id) {
		// TODO Auto-generated method stub

	}

	@Override
	public Employees getData(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employees> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

}
