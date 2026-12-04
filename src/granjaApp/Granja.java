package granjaApp;

import java.util.HashMap;

import simuladorSensores.DatoSensor;
import simuladorSensores.sensores.Sensor;
import sujetos.GestionDeDatosAnomalosSensores;

/**
 * Puente que el simulador ya conoce: cada hilo de sensor llama a recibirDato.
 * Esta clase no es una pantalla. Reparte la lectura al sujeto Observador del
 * sensor de la aplicacion que corresponda.
 * El paquete se llama granjaApp porque el simulador importado lo exige asi.
 */
public class Granja {

	private HashMap<Integer, GestionDeDatosAnomalosSensores> gestiones;

	public Granja() {
		// TODO: crear el HashMap de gestiones, una por sensor activo de sensoresGranja.
	}

	/**
	 * El simulador llama aqui con el sensor que midio y el dato generado.
	 */
	public void recibirDato(Sensor sensor, DatoSensor dato) {
		// TODO: localizar la GestionDeDatosAnomalosSensores de ese sensor
		// (por id o por coordenadas y tipo) y llamar a su recibirDato(dato).
		// Los id del simulador y los id de Model.Sensor no tienen por que coincidir:
		// hay que decidir el criterio de emparejamiento (tipo + coordenadas).
	}

	/**
	 * Registra el sujeto de un sensor recien instalado por el gestor,
	 * para que las lecturas futuras tengan a quien avisar.
	 */
	public void registrarGestion(GestionDeDatosAnomalosSensores gestion) {
		// TODO: guardar la gestion en el mapa, clave = id del sensor de la aplicacion.
	}

	/**
	 * Quita el sujeto cuando el gestor desactiva ese sensor.
	 */
	public void eliminarGestion(int idSensor) {
		// TODO: borrar la gestion del mapa. El hilo del simulador, si existe,
		// se para con ControladorSimulacion.eliminarSensor.
	}

	public GestionDeDatosAnomalosSensores getGestion(int idSensor) {
		// TODO: devolver la gestion de ese id, o null si el sensor no esta activo.
		return null;
	}
}
