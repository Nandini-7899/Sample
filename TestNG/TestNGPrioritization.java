package com.TestNG;

import org.testng.annotations.Test;

public class TestNGPrioritization {
	@Test(priority=1)
	public void AddEmploye()
	{
		System.out.println("Add Employe");
	}
	@Test(priority=2)
	public void EditEmploye()
	{
		System.out.println("Edit Employe");
	}
	@Test(priority=3)
	public void DeleteEmploye()
	{
		System.out.println("Delete Employe");
	}
	@Test(priority=4)
	public void UpdateEmploye()
	{
		System.out.println("Update Employe");
	}
	@Test(priority=5)
	public void SelectEmploye()
	{
		System.out.println("Select Employe");
	}
}
