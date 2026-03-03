package ejercicios;

public class Ejercicio03 {

	public static void main(String[] args) {
		// Definimos el texto y las palabras clave a buscar
		String texto = "El pomelo es un cítrico fascinante que nació de un cruce accidental en el Caribe, destacando por ese perfil de sabor tan único que oscila entre lo ácido, lo dulce y un toque amargo muy característico. Aunque visualmente es similar a una naranja grande, su interior esconde una explosión de vitamina C y antioxidantes que lo convierten en un aliado energético para el desayuno, siempre que estés dispuesto a aceptar su intensidad o a suavizarla con un poco de miel o calor.";
		String[] palabrasClave = { "PoMeLo", "Esternocleidomastoideo", "Sans", "Minecraft", "caribe" };
		// Utilizamos la función palabrasEncontradas y después mostramos los resultados
		String[] palabras = palabrasEncontradas(texto, palabrasClave);
		mostrarResultado(palabras);
	}

	// contienePalabra
	static boolean contienePalabra(String texto, String palabra) {
		// Con LowerCase aseguramos que el contenido de ambas variables esté en
		// minúsculas y con contains vemos si dentro del texto se encuentra la palabra
		// en concreto.
		return texto.toLowerCase().contains(palabra.toLowerCase());
	}

	// palabrasEncontradas
	static String[] palabrasEncontradas(String texto, String[] claves) {

		// Definimos un nuevo array y una variable que será su tamaño más adelante
		String nuevoArray[];
		int tamañoArray = 0;

		// Con un bucle for averiguamos el tamaño que tendrá el array (usamos la funcion
		// palabraActual creada anteriormente porque somos unos genios jeje)
		for (int i = 0; i < claves.length; i++) {
			String palabraActual = claves[i];
			if (contienePalabra(texto, palabraActual)) {
				tamañoArray++;
			}
		}

		// Hacemos que el tamaño del array sea el de la variable tamañoArray
		nuevoArray = new String[tamañoArray];
		// Definimos una variable para avanzar al hueco 1 al guardar una palabra,
		// no siempre como pasaría si usásemos [i]
		int nuevaPosicion = 0;
		// Con otro bucle for añadimos las palabras al Array
		for (int i = 0; i < claves.length; i++) {
			String palabraActual = claves[i];
			if (contienePalabra(texto, palabraActual)) {
				nuevoArray[nuevaPosicion] = palabraActual;
				nuevaPosicion++;
			}
		}
		// Devolvemos el Array
		return nuevoArray;
	}

	// mostrarResultado
	static void mostrarResultado(String[] encontradas) {
		// Comprobamos que el tamaño del array no sea 0, si lo es, avisamos al usuario
		// de que no hay coincidencias en el texto, sino mostramos el array separado por
		// comas usando String.join
		if (encontradas.length == 0) {
			System.out.println("No hay coincidencias.");
		} else {
			System.out.println(String.join(", ", encontradas));
		}
	}

}
