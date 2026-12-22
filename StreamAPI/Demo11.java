package StreamAPI;
import java.util.function.IntBinaryOperator;
public class Demo11 {
	public static void main(String[] args) {
		IntBinaryOperator add=(a,b)->a+b;
		System.out.println(add.applyAsInt(10,20));
	}

}
