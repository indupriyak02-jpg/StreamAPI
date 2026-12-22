package StreamAPI;
import java.util.*;
import java.util.stream.*;
public class Demo6 {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(10,20,25,30,45,55,60);
		numbers.stream()
		.filter(n->n%2==0)
		.forEach(System.out::println);
	}

}
