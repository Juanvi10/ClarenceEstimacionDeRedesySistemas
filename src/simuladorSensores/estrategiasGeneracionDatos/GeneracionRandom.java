package simuladorSensores.estrategiasGeneracionDatos;

import simuladorSensores.DatoSensor;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: GeneracionRandom (Representa una estrategia de generación de medidas de un sensor de forma aleatoria) 
 * 
 * FUNCIONALIDAD QUE LA DISTINGUE:
 *       Genera nueva medida de forma aleatoria.
 *       
 */

public class GeneracionRandom extends GeneradorDatos {

	@Override
	public DatoSensor generarNuevaMedida() {
		double r1;
	    r1 =  ((minValor - 1) + (Math.random() * (maxValor - minValor) + 1));
	    if (verificarNuevaMedida(r1)) 
	    	return new DatoSensor(nombre, r1);
	     else
	    	return null;
	}

}
