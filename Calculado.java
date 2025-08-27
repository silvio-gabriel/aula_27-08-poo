package sem2.aula04;

public class Calculado implements Calculos {

	public void somar() {
		double a = 10, b = 10, c;
		c = a + b;
		System.out.println("soma = " + c);
	}

	public void sub() {
		double a = 10, b = 10, c;
		c = a - b;
		System.out.println("sub = " + c);
	}

	public void mult() {
		double a = 10, b = 10, c;
		c = a * b;
		System.out.println("mult = " + c);
	}

	public void dv() {
		int a = 10, b = 10, c;
		c = a / b;
		System.out.println("div = " + c);
	}

	public void exp() {
		int a = 10, c;
		c = a * a;
		System.out.println("expo = " + c);
	}

}
