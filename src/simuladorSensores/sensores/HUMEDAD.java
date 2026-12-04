package simuladorSensores.sensores;

import granjaApp.Granja;
import simuladorSensores.Coordenadas;
import simuladorSensores.estrategiasGeneracionDatos.GeneradorDatos;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: HUMEDAD (Clase que representa un tipo de sensor específico) 
 * 
 */

public class HUMEDAD extends Sensor{
	
	private static final double minValor = 0;
	private static final double maxValor = 100;
	
	public HUMEDAD(Coordenadas coordenadas, GeneradorDatos generacionDatos, Granja granja){		
		super("HUMEDAD", minValor, maxValor, coordenadas, generacionDatos, granja);
		System.out.println("Creado Sensor HUMEDAD en las coordenadas: " + coordenadas.ToString());
	}
}
