package StreamAPI;
import java.util.*;
public class Demo8 {
	public static void main(String[] args) {
		List<Integer> n=Arrays.asList(10,20,10,30,20,40);
		n.stream()
		.distinct()
		.forEach(System.out::println);
	}

}
