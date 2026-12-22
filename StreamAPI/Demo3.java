package StreamAPI;
import java.util.stream.*;
public class Demo3 {
	public static void main(String[] args) {
		Stream<String> s=Stream.of("java","react","flutter");
		s.forEach(System.out::println);
	}

}
