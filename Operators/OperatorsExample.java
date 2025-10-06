package com.Operators;

public class OperatorsExample {

	public static void main(String[] args) {
		
		int a=20;
		int b=10;
		
		//Arithmetic Operator
		
//		System.out.println(a+b);//30
//		System.out.println(a-b);//10
//		System.out.println(a*b);//200
//		System.out.println(a/b);//2
//		System.out.println(a%b);//20%10 =>10)20(2
		                                   //20
		                                  // ---------
		//Unary Operators                                     //0
		                                     
//		System.out.println(a);
//		System.out.println(++a);//a+1=a //20+1=21
//		System.out.println(a++);//a=a+1 //21
//		System.out.println(a);//22
//		
//		System.out.println(b);//10
//		System.out.println(--b);//b-1=b //10-1=9
//		System.out.println(b--);//b=b-1 //9
//		System.out.println(b);
		
		//Relational Operator
		System.out.println(a==b);//20==10
		System.out.println(a!=b);//true
		System.out.println(a>b);//20>10
		System.out.println(a<b);//false
		System.out.println(a>=b);//true
		System.out.println(a<=b);//false
		
		//Conditional Operator
		//&& and ||
		
		//TT T
		//TF F
		//FT F
		//FF F
		
		//TT T
		//TF T
		//FT T
		//FF F
		
//		System.out.println((a>b)&&(a<b));//20>10&&20<10
//		
//		System.out.println((a>b)||(a<b));//20>10||20<10
		
		//Assignment Operator
		
		System.out.println(a+=5);//a=a+5//20+5=25
		System.out.println(a-=5);//a=a-5//25-5=20
		System.out.println(a*=5);//a=a*5//20*5=100
		System.out.println(a/=5);//a=a/5//100/5=20
		System.out.println(a%=b);//a=a%5//100%5=0
		
		
		
		
		
		
		
		
	}

}
