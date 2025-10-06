package com.Arrays;

import java.util.ArrayList;
import java.util.List;

public class ArraListExample {

	public static void main(String[] args) {
		//List<datatype>arraylistname=new ArrayList<>()
		
		List<Object>arrayList1=new ArrayList<>();
		arrayList1.add(20);
		arrayList1.add(30.6);
		arrayList1.add('A');
		arrayList1.add("Selenium");
		
		for(int i=0;i<=3;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		for(int i=0;i<4;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		for(int i=0;i<arrayList1.size();i++)
		{
			System.out.println(arrayList1.get(i));
		}
		
		for(Object index:arrayList1)
		{
			System.out.println(index);
		}

	}

}
