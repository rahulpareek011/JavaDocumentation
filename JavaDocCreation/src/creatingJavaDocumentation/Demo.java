package creatingJavaDocumentation;

public class Demo {

	public void display() {
		System.out.println("Hello from display method");
	}

	public static void main(String[] args) {
		System.out.println("Main started");

		Demo d1 = new Demo();
		d1.display();
	}

}
