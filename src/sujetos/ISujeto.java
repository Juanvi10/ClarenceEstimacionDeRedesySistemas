package sujetos;

import observadores.IObservador;

/**
 * Sujeto del patron Observador.
 * Conoce a sus observadores y puede darlos de alta, de baja y avisarles
 * de que su estado ha cambiado. En la politica PULL el aviso no lleva la medida:
 * el observador, si sigue interesado, pide el dato con getDatoSensor().
 */
public interface ISujeto {

	/**
	 * Anade un observador a la lista de suscriptores de este sujeto.
	 */
	void inscribir(IObservador observador);

	/**
	 * Quita un observador para que deje de recibir avisos de este sujeto.
	 */
	void borrar(IObservador observador);

	/**
	 * Avisa a los observadores inscritos de que hay un dato nuevo.
	 * No les pasa la medida: cada uno decidira si la pide (PULL).
	 */
	void notificar();
}
