package Assignments;

import java.util.ArrayList;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.HashSet;
import java.util.Stack;
import java.util.TreeSet;
import java.util.TreeMap;


public class CollectionManagement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// 1. HOSPITAL PATIENT MANAGEMENT SYSTEM
		
		System.out.println("----HOSPITAL MANAGEMENT----");
		//ArrayList
		ArrayList<String> patients = new ArrayList<>();
		patients.add("Loga");
		patients.add("Ammu");
		patients.add("Umi");
		System.out.println("Patients:" +patients);
		
		//Deque
		Deque<String> waiting = new ArrayDeque<>();
		waiting.addFirst("Giri");
		waiting.add("Umi");
		waiting.addLast("Harshi");
		System.out.println("Waiting Patients:"+waiting);
		
		//HashMap
		HashMap<Integer,String> patientDetails = new HashMap<>();
		patientDetails.put(8801,"Loga : Fever");
		patientDetails.put(8801,"Valli: Headache");
		patientDetails.put(8801,"Ammu : Cold");
		System.out.println("Patient Details:" + patientDetails);
		
		//priorityQueue
		PriorityQueue<Integer> emergency = new PriorityQueue<>();
		emergency.add(8);
		emergency.add(2);
		emergency.add(6);
		System.out.println("Emergency Priority:"+emergency);
		
		//HashSet
		HashSet<Long> contacts = new HashSet<>();
		contacts.add(7411305401L);
		contacts.add(7411305402L);
		contacts.add(7411305403L);
		System.out.println("Contact Numbers :"+contacts);
		
		//Stack
		Stack<String> visited =new Stack<>();
		visited.push("Loga");
		visited.push("Valli");
		System.out.println("Recently visited patients:"+visited.peek());
		
		//TreeSet
		TreeSet<Integer> patientsId = new TreeSet<>();
		patientsId.add(821);
		patientsId.add(822);
		patientsId.add(823);
	    System.out.println("Sorted patient Ids:"+ patientsId);
	    
	    //TreeMap
	    TreeMap<Integer,String> sortedPatients = new TreeMap<>();
	    sortedPatients.put(821, "Loga");
	    sortedPatients.put(822, "Valli");
	    sortedPatients.put(823, "Umi");
        System.out.println("Sorted Patient Details:"+sortedPatients);
		
		
	// 2. Students Examination Management
        
        System.out.println("\n----STUDENT MANAGEMENT----");
      //ArrayList
      		ArrayList<String> students = new ArrayList<>();
      		students.add("Loga");
      		students.add("Ammu");
      		students.add("Harshi");
      		System.out.println("Students:" +students);
      		
      //Deque
    		Deque<String> registration = new ArrayDeque<>();
    		registration.addFirst("Giri");
    		registration.add("Umi");
    		registration.addLast("Harshi");
    		System.out.println("Registration:"+registration);
	
      //HashMap
    		HashMap<Integer,Integer> marks = new HashMap<>();
    		marks.put(8801,97);
    		marks.put(8801,89);
    		marks.put(8801,88);
    		System.out.println("Student Marks:" + marks);
    		
      //priorityQueue
    		PriorityQueue<Integer> ranking = new PriorityQueue<>();
    	    ranking.add(88);
    		ranking.add(89);
    		ranking.add(97);
    		System.out.println("Ranking:"+ranking);
		
   	  //HashSet
    		HashSet<String> emails = new HashSet<>();
    		emails.add("loga@gmail.com");
    		emails.add("valli@gmail.com");
    		emails.add("ammu@gmail.com");
    		System.out.println("Emails :"+emails);
    		
       //Stack
    		Stack<String> records =new Stack<>();
    		records.push("Loga");
    		records.push("Valli");
    		System.out.println("Latest Records:"+records.peek());
    		
    	//TreeSet
    		TreeSet<Integer> rollNumbers = new TreeSet<>();
    		rollNumbers.add(821);
    		rollNumbers.add(822);
    		rollNumbers.add(823);
    	    System.out.println("Sorted Roll Numbers:"+ rollNumbers);
    	    
       //TreeMap
    	    TreeMap<Integer,String> studentDetails = new TreeMap<>();
    	    studentDetails.put(821, "Loga");
    	    studentDetails.put(822, "Valli");
    	    studentDetails.put(823, "Umi");
            System.out.println("Sorted Student Details:"+studentDetails);
            
            
            
    		    		
       // 3. Online Shopping Order Management 
            
            System.out.println("\n----SHOPPING MANAGEMENT----");
          //ArrayList
          		ArrayList<String> orders = new ArrayList<>();
          		orders.add("Mobile");
          		orders.add("Laptop");
          		orders.add("Watch");
          		System.out.println("Customer Orders:" +orders);
          		
          //Deque
        		Deque<String> pending = new ArrayDeque<>();
        		pending.addFirst("Mobile");
        		pending.add("Laptop");
        		pending.addLast("Watch");
        		System.out.println("Pending Orders:"+pending);
    	
          //HashMap
        		HashMap<Integer,String> orderDetails = new HashMap<>();
        		orderDetails.put(8801,"Mobile : Ordered");
        		orderDetails.put(8801,"Laptop : Processing");
        		orderDetails.put(8801,"Watch : Shipped");
        		System.out.println("Order Details:" + orderDetails);
        		
          //priorityQueue
        		PriorityQueue<Integer> priority = new PriorityQueue<>();
        	    priority.add(6);
        		priority.add(8);
        		priority.add(9);
        		System.out.println("Order Priority:"+priority);
    		
       	  //HashSet
        		HashSet<Integer> customerIds = new HashSet<>();
        		customerIds.add(8801);
        		customerIds.add(8802);
        	    customerIds.add(8803);
        		System.out.println("Customer Ids :"+ customerIds);
        		
           //Stack
        		Stack<String> cancelled =new Stack<>();
        		cancelled.push("Mobile");
        		cancelled.push("Laptop");
        		cancelled.push("Watch");
        		System.out.println("Recently Cancelled:"+cancelled.peek());
        		
        	//TreeSet
        		TreeSet<Integer> productIds = new TreeSet<>();
        		productIds.add(821);
        		productIds.add(822);
        		productIds.add(823);
        	    System.out.println("Sorted Product Ids:"+ productIds);
        	    
           //TreeMap
        	    TreeMap<Integer,String> sortedOrders = new TreeMap<>();
        	    sortedOrders.put(821, "Loga");
        	    sortedOrders.put(822, "Valli");
        	    sortedOrders.put(823, "Umi");
                System.out.println("Sorted Order Details:"+sortedOrders);
        		    		
		
		}

}
