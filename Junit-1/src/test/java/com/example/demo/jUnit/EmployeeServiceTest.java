package com.example.demo.jUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.entity.Employees;
import com.example.demo.service.EmpService;
import com.example.demo.service.EmpServiceImpl;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

	@InjectMocks
	EmpServiceImpl serviceTest;

	@Test
	public void positiveScenario() {
		Employees e = new Employees();
		e.setId(1);
		e.setName("avbxmcn");
		boolean b = serviceTest.validate(e);

		assertEquals(true, b);

	}

	@Test
	public void negativeScenario() {

		Employees e = new Employees();
		e.setId(1);
		e.setName("a");

		boolean actualResult = serviceTest.validate(e);
		assertEquals(false, actualResult);
	}
	@Test
	public void exceptionScenarioTest() {
		Employees e = new Employees();
		e.setId(1);
		e.setName(null);
		
		assertThrows(RuntimeException.class, () -> {
			serviceTest.validate(e);
		});
	}
}
