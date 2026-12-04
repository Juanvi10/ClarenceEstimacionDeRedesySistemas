package simuladorSensores.sensores;

import granjaApp.Granja;
import simuladorSensores.Coordenadas;
import simuladorSensores.estrategiasGeneracionDatos.GeneradorDatos;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: CO2 (Clase que representa un tipo de sensor específico) 
 * 
 */

public class CO2 extends Sensor{
	
	private static final double minValor = 0;
	private static final double maxValor = 40000;
	
	public CO2(Coordenadas coordenadas, GeneradorDatos generacionDatos, Granja granja){		
		super("CO2", minValor, maxValor, coordenadas, generacionDatos, granja);
		System.out.println("Creado Sensor CO2 en las coordenadas: " + coordenadas.ToString());
	}

}
