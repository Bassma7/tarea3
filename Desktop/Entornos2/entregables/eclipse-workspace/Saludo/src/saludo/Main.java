package saludo;

public class Main {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.println("Introduce tu nombre:");
		String nombre = sc.nextLine();
		System.out.println("¡Hola, " + nombre + "!");
		sc.close();
	}

}
