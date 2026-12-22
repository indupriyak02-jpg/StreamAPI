package StreamAPI;
import java.util.*;
public class Demo7 {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("java","python","spring");
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
	}

}
