package miPaquete;

import miPaquete.Compartido;

public class Corrector extends Thread {

	private Compartido compartido;
	private boolean correcta = true;
	private String ultimaPalabra = "";

	// Declaramos el constructor para la palabra compartida
	public Corrector(Compartido compartido) {
		this.compartido = compartido;
	}

	public void run() {
		// Se declaran decisiones de entrar al bucle para poner bien la varible de
		// palabra
		while (!compartido.palabra.equals("Fin")) {
			String palabra = compartido.palabra;
			if (!palabra.equals("") && !palabra.equals(ultimaPalabra)) {
				if (palabra.charAt(0) >= 65 && palabra.charAt(0) <= 90) {
					for (int i = 1; i < palabra.length(); i++) {
						if (palabra.charAt(i) >= 65 && palabra.charAt(i) <= 90) {
							correcta = false;
						}
					}
				} else {
					correcta = false;
				}

				if (!correcta) {
					char primeraLetra = Character.toUpperCase(palabra.charAt(0));
					String resto = palabra.substring(1).toLowerCase();
					System.err.println("La palabra está mal");
					System.out.println("Corrección: " + primeraLetra + resto);
				} else {
					System.out.println("La palabra está bien");
				}

				correcta = true;
				ultimaPalabra = palabra;
			}

			// Ponemos un poco de sleep para evitar mucho consumo
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
