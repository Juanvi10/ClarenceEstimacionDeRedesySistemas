package Model;

/**
 * El enunciado general pide que cada sesion deje una traza de las acciones
 * relevantes de la aplicacion y del entorno simulado (alta de sensor, lectura,
 * alerta, suscripcion, logout). La fase 2 no la tiene; se anade aqui vacia.
 */
public class TrazaSesion {

	private final String nombreFichero = "trazaSesion";

	public TrazaSesion() {
		// TODO: abrir o preparar el fichero de traza de esta ejecucion.
	}

	/**
	 * Anade una linea con el momento y el texto de la accion.
	 */
	public void registrar(String accion) {
		// TODO: escribir la accion en trazaSesion. Ejemplos:
		// "operario ana1 se suscribe al sensor 3",
		// "sensor 3 CO2 lectura 3500 ppm ANOMALA".
	}

	public void cerrar() {
		// TODO: cerrar el fichero al terminar la sesion, en el logout.
	}
}
