package com.TestNG;

import org.testng.annotations.Test;

public class TestNGEnabled {
	@Test
	public void AddEmploye()
	{
		System.out.println("Add Employe");
	}
	@Test(enabled=false)
	public void EditEmploye()
	{
		System.out.println("Edit Employe");
	}
	@Test
	public void DeleteEmploye()
	{
		System.out.println("Delete Employe");
	}
	@Test
	public void UpdateEmploye()
	{
		System.out.println("Update Employe");
	}
	@Test(enabled=false)
	public void SelectEmploye()
	{
		System.out.println("Select Employe");
	}
}
