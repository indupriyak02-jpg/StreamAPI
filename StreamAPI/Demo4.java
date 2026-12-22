package StreamAPI;
import java.util.stream.*;
public class Demo4 {
	public static void main(String[] args) {
		Stream.generate(()->"java")
		.limit(5)
		.forEach(System.out::println);
	}

}
