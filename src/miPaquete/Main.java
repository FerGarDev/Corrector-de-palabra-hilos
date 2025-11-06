package miPaquete;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String palabra = "";
		// Declaracion del objeto para la variable compartida
		Compartido compartido = new Compartido();
		// Declaracion del hilo y se pone la prioridad como indicada ademas de iniciarlo
		Corrector corrector = new Corrector(compartido);
		corrector.setPriority(Thread.MIN_PRIORITY);
		corrector.start();
		// Tenemos un bucle en cual se leera la palabra y luego se pondra y actualizara
		// la nueva palabra en el hilo Corrector gracias a la clase compartido
		do {
			palabra = sc.nextLine();
			compartido.palabra = palabra;
		} while (!palabra.equals("Fin"));

		// Cerramos el hilo Corrector de manera eficaz para que deje de ejecutarse
		try {
			corrector.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Fin del programa");

	}

}
