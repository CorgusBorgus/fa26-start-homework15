import edu.uwm.cs251.Rational;
import java.util.Scanner;

public class FracCalc {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		while (true) {
			System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
			String[] inputs = s.nextLine().split(" ");
			try {
				Rational frac1 = Rational.fromString(inputs[0]);
				Rational frac2 = Rational.fromString(inputs[2]);
				if(inputs[1].equals("+")) {
					System.out.println("result is " + frac1.add(frac2).toString());
				} else
				if(inputs[1].equals("-")) {
					System.out.println("result is " + frac1.add(frac2.neg()).toString());
				} else
				if(inputs[1].equals("*")) {
					System.out.println("result is " + frac1.mul(frac2).toString());
				} else
				if(inputs[1].equals("/")) {
					System.out.println("result is " + frac1.mul(frac2.inv()).toString());
				} else {
					System.out.println("Unrecognized function " + inputs[1]);
				}
			} catch (Exception err) {
				System.err.println(err.getClass() + ": " + err.getMessage());
			}
		}
	}
}
