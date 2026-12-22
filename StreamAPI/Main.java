package StreamAPI;

import java.util.*;
import java.util.stream.*;

class Employee{
	int id;
	String name;
	double salary;
	Employee(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public String toString() {
		return id+""+name+""+salary;
	}
}
public class Main {
	public static void main(String[] args) {
		List<Employee> employees=Arrays.asList(
				new Employee(101,"indu",50000),
				new Employee(102,"joshna",43000),
				new Employee(103,"monika",35000),
				new Employee(104,"lokeswari",35000)
				);
		System.out.println("UPPERCASE NAMES:");
		employees.stream()
		.map(e->e.name.toUpperCase())
		.forEach(System.out::println);
		System.out.println("\nSALARY AFTER 10% INCREMENT:");
		employees.stream()
		.map(e->e.salary+(e.salary*0.10))
		.forEach(System.out::println);
		System.out.println("\nEMPLOYEE NAMES:");
		List<String> names=employees.stream()
				.map(e->e.name)
				.collect(Collectors.toList());
		System.out.println(names);
	}

}
