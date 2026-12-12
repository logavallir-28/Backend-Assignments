package Tests;

import java.util.Scanner;
import java.util.ArrayList;

public class Java_Mock_Test {

	Scanner sc= new Scanner(System.in);
	
	//1. Swap two integer 
	public class swap{
		public static void main(String[] args) {
			int a = 10;
			int b = 20;
			int temp;
			
			temp =a;
			a=b;
			b=temp;
			
			System.out.println("A:"+a);
			System.out.println("B:"+b);
					
		}
	}
	
	//2.Leap Year
	
	public class LeapYear{
		public static void main(String[] args) {
			
			int year =2024;
			
			if (year%4==0) {
				if(year%100==0) {
					System.out.println("Its a Leap Year");
				}else{
					System.out.println("Its not a Leap Year");
				}
			}
		}
	}
	
	// 3.Multiplication Table
	
	public class Multiplication{
		public static void main(String[] args) {
			
			int n=5;
			
			for(int i=1;i<=10;i++) {
				System.out.println(n+"x"+i+"="+(n*i));
			}
		}
	}
	
	//4. Break:
	//     a.Terminates the loop completely
	//     b.Controls moves outside the loop

	
	//   Continue
	//     a. Skips the current iteration
	//     b. Continues with the next iteration
	
	public class BreakContinue{
		public static void main(String[] args){
         System.out.println("Break:");
         for(int i=1;i<=5;i++) {
        	 if(i==3) {
        		 break;
        	 }
        	 System.out.println(i);
        	 }
         System.out.println("Continue:");
         for (int i=1;i<=5;i++) {
        	 if(i==3) {
        		 continue;
        	 }
        	 System.out.println(i);
         }
        }
	}
	
	//5.Count the numbEr of character
	
	public class Count{
		public static void main(String[] args) {
			
			String name="Java Programming";
			int count = name.length();
			System.out.println("Number of characters:"+count);
		}
	}
	
	
	// 6.Bank account using constructors and methods
	
	class BankAccount{
		int accountNumber;
		String holderName;
		double balance;
		BankAccount(int accountNumber, String holderName, double balance){
			this.accountNumber=accountNumber;
			this.holderName=holderName;
			this.balance=balance;
		}
		void deposite(double amount) {
			balance=balance+amount;
			System.out.println("Amount deposited:"+amount);
		}
		void displayBalance() {
			System.out.println("Account Number:"+accountNumber);
			System.out.println("Holder Name:"+holderName);
			System.out.println("Balance:"+balance);
		}
	}
	
	public class Main{
		public static void main(String[] args) {
			BankAccount b = new BankAccount (101,"Loga",5000);
			b.deposite(2000);
			b.displayBalance();
			
			}
	}
	
	//7.Polymorphism using shapes
	
	class Shape{
		void calculateArea() {
			System.out.println("Calculating area");
		}
	}
	
	class Rectangle extends Shape{
		void calculationArea() {
			int l=10;
			int b=5;
			System.out.println("Rectangle Area:"+(l*b));
		}
	}
	class Circle extends Shape{
		void calculationArea() {
			double radius = 5;
			System.out.println("Circle Area:"+(3.14*radius*radius));
		}
	}
	
	public class Main{
		public static void main(String[] args) {
			Shape s;
			s.new Rectangle();
			s.calculateArea();
			s=new Circle();
			s.calculateArea();
		}
	}
	
	//8.SecondLargest
	
	public class SecondLargest{
		public static void main(String[] args) {
			int a[]= {10,20,30,40,50};
			int largest= Integer.MIN_VALUE;
			int second=  Integer.MIN_VALUE;
			for(int i =0;i<a.length;i++) {
				if(a[i]>largest) {
					second=largest;
					largest=a[i];
				}
				else if(a[i]>second && a[i]!=largest) {
					second=a[i];
				}
			}
			System.out.println("Second Largest:"+second);
		}
	}
	
	//9.Encapsulation using getter and setter
	
	class Student{
		private int id;
		private String name;
		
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
	}
	
	public class Main{
		public static void main(String[] args) {
			Student s=new Student();
			s.setId(888);
			s.setName("Loga");
			System.out.println("Student ID:"s.getId());
			System.out.println("Student Name:"+s.getName());
		}
	}
	
	
	// 10.ArrayList
	public class CitySearch{
		public static void main(String[] args) {
			ArrayList<String> cities = new ArrayList<>();
			cities.add("Banglore");
			cities.add("Mysore");
			cities.add("Udupi");
			
			String search = "Banglore";
			if(cities.contains(search)) {
				System.out.println("City is Present");
			}else {
				System.out.println("City is not Present");
			}
  		}
	}
	
	//12.Lambda Function
	
	interface Greeting{
		void message();
	}
	public class Lambda{
		public static void main(String[] args) {
			Greeting g=()->{
				System.out.println("Welcome to Java");
			};
			g.message();
		}
	}
	
	//13.Exception Handling
	
	public class Division{
		public static void main (String [] args) {
			System.out.println("Enter first number");
			int a=sc.nextInt();
			System.out.println("Enter second number");
			int b=sc.nextInt();
			try {
				int result=a/b;
				System.out.println("Result:"+result);
			}catch(ArithmeticException e) {
				System.out.println("Cannot divide by zero");
			}
			sc.close();
		}
	}
}
