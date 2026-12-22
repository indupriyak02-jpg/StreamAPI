package StreamAPI;
import java.util.stream.*;
public class Demo5 {
	public static void main(String[] args) {
		Stream.iterate(1,n->n+1)
		.limit(100)
		.forEach(System.out::println);
	}

}
