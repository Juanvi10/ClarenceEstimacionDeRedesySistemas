package sujetos;

import observadores.IObservador;
import simuladorSensores.DatoSensor;

import java.util.ArrayList;

/**
 * Sujeto concreto que exige el enunciado de la fase final.
 * Hay una instancia por sensor instalado en la granja. Guarda la ultima lectura
 * de ese sensor y, cuando llega otra, avisa solo a los operarios suscritos.
 * Politica de comunicacion: PULL. notificar() no envia el valor; el operario
 * lo pide con getDatoSensor() si todavia quiere recibirlo.
 */
public class GestionDeDatosAnomalosSensores implements ISujeto {

	private int idSensor;
	private String tipo;
	private int coordX;
	private int coordY;
	private DatoSensor ultimoDato;
	private ArrayList<IObservador> suscriptores;

	/**
	 * Prepara el sujeto de un sensor ya dado de alta en la fase 2
	 * (id, tipo y coordenadas de Model.Sensor).
	 */
	public GestionDeDatosAnomalosSensores(int idSensor, String tipo, int coordX, int coordY) {
		// TODO: guardar id, tipo y coordenadas, dejar ultimoDato a null
		// y crear la lista de suscriptores vacia.
	}

	@Override
	public void inscribir(IObservador observador) {
		// TODO: anadir el observador a suscriptores si no estaba ya.
		// Se llama al confirmar "Suscribirse a Sensor".
	}

	@Override
	public void borrar(IObservador observador) {
		// TODO: quitar el observador de suscriptores.
		// Se llama al confirmar "Desvincularse de Sensor".
	}

	@Override
	public void notificar() {
		// TODO: recorrer suscriptores y llamar a actualizar(this) en cada uno.
		// No pasar la medida: el observador la pedira (PULL).
	}

	/**
	 * Punto de entrada de una lectura nueva del simulador para este sensor.
	 * Guarda el dato como estado actual y despues avisa a los suscriptores.
	 */
	public void recibirDato(DatoSensor dato) {
		// TODO: guardar dato en ultimoDato y llamar a notificar().
	}

	/**
	 * Dato que el observador pide despues del aviso (lado PULL).
	 */
	public DatoSensor getDatoSensor() {
		// TODO: devolver ultimoDato.
		return null;
	}

	public int getIdSensor() {
		// TODO: devolver idSensor.
		return 0;
	}

	public String getTipo() {
		// TODO: devolver tipo (CO2, NH3, HUMEDAD, TEMP_INTERNA, TEMP_EXTERNA).
		return null;
	}

	public int getCoordX() {
		// TODO: devolver coordX.
		return 0;
	}

	public int getCoordY() {
		// TODO: devolver coordY.
		return 0;
	}
}
