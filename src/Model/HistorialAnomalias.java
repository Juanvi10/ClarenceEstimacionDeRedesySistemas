package Model;

import java.util.ArrayList;

/**
 * Al hacer logout el operario "LoginName", el enunciado pide un fichero
 * llamado exactamente asi (sin extension) con las medidas anomales que recibio
 * y el sensor que las ocasiono.
 */
public class HistorialAnomalias {

	private String loginName;
	private ArrayList<MedidaAnomala> medidas;

	public HistorialAnomalias(String loginName) {
		// TODO: guardar loginName y crear la lista de medidas vacia.
	}

	public void anadir(MedidaAnomala medida) {
		// TODO: anadir la medida a la lista de esta sesion.
	}

	public ArrayList<MedidaAnomala> getMedidas() {
		// TODO: devolver las medidas acumuladas.
		return null;
	}

	/**
	 * Crea o sobreescribe el fichero cuyo nombre es el login del operario.
	 */
	public void guardarEnFichero() {
		// TODO: escribir en un fichero llamado loginName una linea por medida
		// usando MedidaAnomala.formatearLinea(). Si no hubo anomalias, dejar
		// el fichero creado indicando que no recibio medidas anomales.
	}
}
