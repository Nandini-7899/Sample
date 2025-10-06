package com.Strings;

import java.util.Arrays;

public class StringComparisionExample {

	public static void main(String[] args) {
		
		String s1="Livetech";
		System.out.println(s1);
		String s2="Livetech123@gmail.com";
		System.out.println(s2);
		
		System.out.println(s1+"      "+s2);
		
		//equals()
		
		String s3="Hello";
		String s4="hello";
		
		System.out.println(s3.equals(s4));
		
		//equlsIgnoreCase()
		System.out.println(s3.equalsIgnoreCase(s4));
		
		//contains()
		System.out.println(s3.contains("h"));
		
		//startsWith()
		System.out.println(s4.startsWith("h"));
		System.out.println(s4.startsWith("q"));
		
		//endWth()
		System.out.println(s3.endsWith("y"));
		
		//length()
		
		System.out.println(s3.length());
		System.out.println(s2.length());
		
		//trim()
		
		String s5="  Hello World  ";
		System.out.println(s5);
		System.out.println(s5.trim());
		
		//toLowerCase()
		System.out.println(s3.toLowerCase());
		
		//toUpperCase()
		System.out.println(s2.toUpperCase());
		System.out.println(s4.toUpperCase());
		
		//indexOf()
		System.out.println(s5.indexOf("o"));
		//lastIndexOf()
		System.out.println(s5.lastIndexOf("o"));
		
		//substring
		String s6="Java Classes";
		System.out.println(s6.substring(6));
		System.out.println(s6.substring(0, 9));
		
		//chatAt()
		System.out.println(s6.charAt(8));
		
		//split()
		String s7="Th@is i@smy c@las@s";
		System.out.println(s7.split("@"));
		System.out.println(Arrays.toString(s7.split("\\@")));
		
		//replace()
		
		System.out.println(s7.replace("@", "$"));
		
		//replaceAll()
		System.out.println(s7.replaceAll("Th@is i@smy c@las@s", "New Class"));
		
	}

}
