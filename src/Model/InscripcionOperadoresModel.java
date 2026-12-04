package Model;

import java.util.HashMap;
import java.util.HashSet;

/**
 * Persistencia de que operario esta inscrito a que sensores.
 * Fichero exigido en la fase final: "operadoresSensores".
 * Misma idea que usuariosGranja y sensoresGranja: HashMap en memoria,
 * se carga al abrir la aplicacion y se vuelca al hacer logout.
 */
public class InscripcionOperadoresModel {

	private HashMap<String, HashSet<Integer>> inscripciones;
	private final String nombreFichero = "operadoresSensores";

	public InscripcionOperadoresModel() {
		// TODO: crear el HashMap (login -> conjunto de id de sensor) y llamar a recoverBD().
	}

	/**
	 * El operario logueado queda suscrito al sensor indicado.
	 */
	public void suscribir(String loginName, int idSensor) {
		// TODO: anadir idSensor al conjunto de ese login. Crear el conjunto si no existe.
	}

	/**
	 * El operario deja de monitorear ese sensor.
	 */
	public void desuscribir(String loginName, int idSensor) {
		// TODO: quitar idSensor del conjunto de ese login.
	}

	public boolean estaSuscrito(String loginName, int idSensor) {
		// TODO: true si ese login tiene ese id en su conjunto.
		return false;
	}

	public HashSet<Integer> sensoresDe(String loginName) {
		// TODO: devolver los id de sensor a los que esta suscrito ese operario.
		return null;
	}

	/**
	 * Quien debe enterarse cuando cambia un sensor concreto.
	 */
	public HashSet<String> operadoresDe(int idSensor) {
		// TODO: recorrer el mapa y devolver los login que contienen ese id.
		return null;
	}

	/**
	 * Escribe operadoresSensores. Llamar junto a usuarioModel.dump() y sensorModel.dump()
	 * dentro de UsuarioControl.cerrarSesionSeguro().
	 */
	public void dump() {
		// TODO: una linea por inscripcion, por ejemplo login + tabulador + idSensor.
	}

	/**
	 * Recupera operadoresSensores si el fichero existe. Si no existe, no hace nada.
	 */
	public void recoverBD() {
		// TODO: leer el fichero y rellenar el HashMap. Ignorar lineas vacias o mal formadas.
	}
}
