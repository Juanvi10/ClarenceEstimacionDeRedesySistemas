package simuladorSensores;

import java.text.DecimalFormat;
import java.util.GregorianCalendar;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: DatoSensor (Clase que gestiona la medición de un sensor) 
 * 
 * FUNCIONALIDAD:
 *       (1) Gestiona la información inherente a una medida producida por un sensor: 
 *       		valor de la medida: valor; momento en el que se produjo la medida: fecha
 *       		precondición: el valor de la medida es válida
 *       
 *       (2) Permite al desarrollador obtener información acerca de la medición (toString())
 *       
 */

public class DatoSensor {
	private String            nombre;
	
	private double            valor;
	private GregorianCalendar fecha;
	
	/**
	 * Cada dato que genera el sensor tiene: nombre del sensor, la medida generada por el sensor, la fecha en la que se generó la medida
	 * @param nombre: nombre del sensor
	 * @param valor: medida generada por el sensor
	 */
	public DatoSensor(String nombre, double valor){
		this.nombre = nombre;
		this.valor  = valor;
		this.fecha  = new GregorianCalendar();
	}
	
	public String getNombre(){
		return nombre;
	}
	
	public double getValor(){
		return valor;
	}

	public String toString(){
		DecimalFormat df = new DecimalFormat("0.0000");	
		return String.format("%-25s", nombre) + " " 
				+ String.format("%10s",df.format(valor)) + "  " 
				+ fecha.getTime();
	}
}
