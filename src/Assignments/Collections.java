package Assignments;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class Collections {
	
	class car{
		String carname="Mercedes";
		
		class Engine{
			String engine="Petrol";
			
			void display() {
				System.out.println("Car Name:"+carname);
				System.out.println("Engine:"+engine);
			}
		}
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
    // 1.INNER CLASS
		System.out.println("----INNER CLASS----");
		Collections object = new Collections();
		Collections.car car = object.new car();
		Collections.car.Engine engine = car.new Engine();
		engine.display();
		
   // 2. ARRAYLIST
		
		System.out.println("\n----ARRAYLIST----");
		
		ArrayList<String> students = new ArrayList<>();
		students.add("Loga");
		students.add("Valli");
		students.add("Giri");
		students.add("Laks");
		students.add("Umi");
		
		for(int i=0;i<students.size();i++) {
			System.out.println(students.get(i));
		}
		
   // 3.HASHSET
		
		System.out.println("\n----HASHSET----");
		
		HashSet<Integer> numbers = new HashSet<>();
	    numbers.add(10);
	    numbers.add(80);
	    numbers.add(05);
	    numbers.add(60);
	    numbers.add(18);
	    numbers.add(29);
	    numbers.add(31);
	    numbers.add(15);
	    numbers.add(50);
	    numbers.add(70);
	    
	    for(Integer num : numbers) {
	    	System.out.println(num);
	    }
	    
	// 4.HASMAP
	    
	    System.out.println("\n----HASHMAP----");
	    
	    HashMap<Integer,String> employee = new HashMap<>();
	    employee.put(12345,"Loga");
	    employee.put(12346,"Valli");
	    employee.put(12347,"Giri");
	    employee.put(12348,"Umi");
	    
	    for (Integer key:employee.keySet()) {
	    	System.out.println(key+":"+ employee.get(key));
	    }
	}

}

