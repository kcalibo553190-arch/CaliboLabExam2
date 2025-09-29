import java.util.ArrayDeque;
import java.util.PriorityQueue;

class Patient{
	String name;
    int priority;
    String condition;
    String arivalTime;
    
 public Patient(String name, int priority, String condition, String arivalTime) {
	
	 this.name = name;
	 this.priority = priority;
	 this.condition = condition;
	 this.arivalTime = arivalTime;

 }
 
 String display() {
	return name +" "+ priority +" "+condition +" "+ arivalTime;
	 
 }
 
}

class ERQueue{
	static  PriorityQueue<Integer> p = new PriorityQueue<>();
	void arrive(String name, int priority, String condition, String time){
		System.out.println(name +" "+ priority+" "+condition+" "+time);
	
		 p.add(priority);
		
	}
	void treatNext() {
		System.out.println("treating the next patient");
	}
	
    void displayQueue() {
		for(Integer d: p) {
			System.out.println(d);
		}
	}
}

public class Main{
	
	public static void main(String[] args){
		ERQueue er = new ERQueue();
		 
		er.arrive("Pedro Cruz", 1, "Head injury - NOW UNCONSCIOUS ⚠️", "23:52");
		er.arrive("Carlos Mendoza", 2, "Compound fracture - leg", "23:50");
		er.arrive("Lisa Wang", 2, "Severe asthma attack", "23:56");
		er.arrive("Maria Santos", 3, "Deep laceration on arm", "23:48");
		er.arrive("Ana Lim", 4, "Sprained ankle", "23:49");
		 
		er.displayQueue();
		er.treatNext();
		er.displayQueue();
	}
}