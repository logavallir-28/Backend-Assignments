package Assignments;

import java.util.Scanner;

public class StringbufferandDeadlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//1.SRING
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("------STRING------ ");
		System.out.println("Enter a sentence: ");
		String string=sc.nextLine();
		int vowels = 0,consonants = 0,spaces = 0;
		for(int i=0;i<string.length();i++) {
			char ch=Character.toLowerCase(string.charAt(i));
			if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				vowels++;
			}
				else if (ch>='a' && ch <= 'z') {
					consonants++;
				}
				else if(ch ==' ') {
					spaces++;
				}
			}
		System.out.println("Vowels:"+vowels);
		System.out.println("Consonants:"+consonants);
		System.out.println("Spaces:"+spaces);
		
		
		//2. STRINGBUFFER AND STRINGBUILDER
		
		System.out.println("\n------STRINGBUFFER AND STRINGBUILDER------ ");
		StringBuffer buffer = new StringBuffer("Hello");
		System.out.println("Reverse:"+buffer.reverse());
		StringBuilder builder = new StringBuilder("Java");
		builder.append("Programming");
		System.out.println("Append :"+builder);
		
		
		//3.DEADLOCK
		
		System.out.println("\n ------DEADLOCK------ ");
		String resource1= "Resource 1";
		String resource2= "Resource 2";
		
		Thread t1= new Thread(new Runnable(){
			public void run() {
			synchronized(resource1) {
				System.out.println("Thread 1 locked Resource 1");
				try {
					Thread.sleep(1000);
				}catch(Exception e){
					System.out.println(e);
			}
					synchronized(resource2) {
						System.out.println("Thread 1 locked Resource 2");			
					}
			     }
			   }
			});
		
		Thread t2 = new Thread(new Runnable(){
			public void run() {
			synchronized(resource2) {
				System.out.println("Thread 2 locked Resource 1");
				try {
					Thread.sleep(1000);
				}catch(Exception e){
					System.out.println(e);
			}
					synchronized(resource1) {
						System.out.println("Thread 2 locked Resource 2");
					}
				}
			 }
			});
		
           t1.start();
           t2.start();
           sc.close();
	}

}
