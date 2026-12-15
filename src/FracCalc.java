import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
				
				if (!s.hasNext()) {
                    break;
                }

                Rational r1 = Rational.fromString(s.next());
                String op = s.next();
                Rational r2 = Rational.fromString(s.next());

                Rational result;

                switch (op) {
                case "+":
                    result = r1.add(r2);
                    break;

                case "-":
                    result = r1.add(r2.neg());
                    break;

                case "*":
                    result = r1.mul(r2);
                    break;

                case "/":
                    result = r1.mul(r2.inv());
                    break;

                default:
                    System.out.println("Invalid operation");
                    continue;
                }

                System.out.println("result is " + result);
			}
		}

	}

}
