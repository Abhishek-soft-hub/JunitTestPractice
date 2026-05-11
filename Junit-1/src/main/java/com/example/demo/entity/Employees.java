package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employees {
	@Id
	private int id;
	private String name;
	private int salery;
	private String add;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalery() {
		return salery;
	}

	public void setSalery(int salery) {
		this.salery = salery;
	}

	public String getAdd() {
		return add;
	}

	public void setAdd(String add) {
		this.add = add;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salery=" + salery + ", add=" + add + "]";
	}

	public Employees(int id, String name, int salery, String add) {
			super();
			this.id = id;
			this.name = name;
			this.salery = salery;
			this.add = add;
		}

	public Employees() {
			super();
			// TODO Auto-generated constructor stub
		}

}
