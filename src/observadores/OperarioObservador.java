package observadores;

import java.util.ArrayList;

import Model.MedidaAnomala;
import sujetos.GestionDeDatosAnomalosSensores;

/**
 * Observador concreto: el operario que esta logueado, no la ventana Swing Operador.
 * Puede estar inscrito en varios sensores. Cuando un sensor avisa, decide si sigue
 * queriendo ese dato y, si es asi, lo pide al sujeto (PULL). Si la lectura incumple
 * el Real Decreto, la guarda para mostrarla en alertas y volcarla al fichero de logout.
 */
public class OperarioObservador implements IObservador {

	private String loginName;
	private ArrayList<MedidaAnomala> anomaliasRecibidas;

	/**
	 * Crea el observador del operario identificado por su login.
	 */
	public OperarioObservador(String loginName) {
		// TODO: guardar loginName y crear la lista de anomalias vacia.
	}

	@Override
	public void actualizar(GestionDeDatosAnomalosSensores sujeto) {
		// TODO: PULL. Si quiereRecibirDato(sujeto), pedir sujeto.getDatoSensor().
		// Comprobar el valor con RDGuardian. Si es anomalo, crear una MedidaAnomala
		// (id, tipo, coordenadas, valor) y guardarla en anomaliasRecibidas.
	}

	/**
	 * El observador decide si todavia quiere el dato que el sujeto posee.
	 * Falso si se desvinculo de ese sensor aunque el aviso ya estuviera en marcha.
	 */
	public boolean quiereRecibirDato(GestionDeDatosAnomalosSensores sujeto) {
		// TODO: consultar InscripcionOperadoresModel para este loginName y el id del sujeto.
		return false;
	}

	public void registrarAnomalia(MedidaAnomala medida) {
		// TODO: anadir la medida a anomaliasRecibidas.
	}

	public ArrayList<MedidaAnomala> getAnomaliasRecibidas() {
		// TODO: devolver las anomalias de esta sesion, para la pantalla de alertas
		// y para el fichero que se crea al hacer logout.
		return null;
	}

	public String getLoginName() {
		// TODO: devolver loginName.
		return null;
	}
}
