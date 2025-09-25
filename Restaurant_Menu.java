package com.user_input;

import java.util.Scanner;

public class Restaurant_Menu
{
	Scanner obj=new Scanner(System.in);

	int bill=0;

	int dis=0;
	
	void meth1()
	{
		System.out.println("----WELCOME TO THE ABHI RESTAURANT------");
	    System.out.println();
		System.out.println("please order your menu");
		System.out.println("A Restaurant offers 3 categories\n 1. Starters "
				+ "\n 2. Main Course \n 3. Desserts");
	
		System.out.println();
		System.out.println("plese Enter you choice: ");
		
		
		for(int i=1;i<=5;i++)
		{
			System.out.print("Enter category for customer:  "+i+" :--> ");
			int choice=obj.nextInt();
		
	
		switch(choice)
		{
		case 1:
			System.out.print("your order starters ₹100 \n");
			System.out.println();
			bill=bill+100;
			break;
		case 2:
			System.out.print("your order Main Course ₹200 \n");
			System.out.println();
			bill=bill+200;
			break;
		case 3:
			System.out.print("your order is Dessert ₹150 \n");
			System.out.println();
			bill=bill+150;
			break;
		default:
			System.out.println("please Enter choice between 1 to 3: ");
			break;
		  }
       }
		
		if(bill>500)
		{
			 dis=bill*10/100;
			System.out.println("your discount Amount is: "+dis);
		}
		else
		{
			System.out.println("you don't get discount");
		}
		
		System.out.println();
		System.out.println("total bill= "+bill);
		System.out.println("final bill After discount= "+(bill-dis));
		
	}
   public static void main(String[] args)
   {
	   new Restaurant_Menu().meth1();
  }
}
