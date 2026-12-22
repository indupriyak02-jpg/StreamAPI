package StreamAPI;
import java.util.*;
public class Demo10 {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(50,40,2,3);
		int min=number.stream()
				.min(Integer::compareTo)
				.orElseThrow();
		System.out.println(min);
		int max=number.stream()
				.max(Integer::compareTo)
				.orElseThrow();
		System.out.println(max);
				
	}

}
