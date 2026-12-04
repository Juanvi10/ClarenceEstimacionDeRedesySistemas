package observadores;

import sujetos.GestionDeDatosAnomalosSensores;

/**
 * Observador del patron Observador con politica PULL.
 * Solo recibe el aviso de que el sujeto ha cambiado. El dato se pide despues
 * al propio sujeto, si el observador todavia quiere recibirlo.
 */
public interface IObservador {

	/**
	 * Reaccion al aviso del sujeto. No recibe la medida como parametro.
	 *
	 * @param sujeto sujeto que acaba de cambiar y al que se le puede pedir el dato
	 */
	void actualizar(GestionDeDatosAnomalosSensores sujeto);
}
