package StreamAPI;
import java.util.*;
public class Demo9 {
	public static void main(String[] args) {
		List<Integer> n=Arrays.asList(9,3,2,6,4,5,1,6,7);
		n.stream()
		.sorted()
		.forEach(System.out::println);
		System.out.println("\n");
		n.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
	}

}
