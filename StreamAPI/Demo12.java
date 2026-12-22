package StreamAPI;
import java.util.function.Consumer;
public class Demo12 {
	static void display(String name) {
		System.out.println(name);
		}
	public static void main(String[] args) {
		Consumer<String> c=Demo12 ::display;
		c.accept("Java");
		
	}
}
