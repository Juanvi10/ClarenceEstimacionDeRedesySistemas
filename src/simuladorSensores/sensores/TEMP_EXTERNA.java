package simuladorSensores.sensores;

import granjaApp.Granja;
import simuladorSensores.Coordenadas;
import simuladorSensores.estrategiasGeneracionDatos.GeneradorDatos;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: TEMP_EXTERNA (Clase que representa un tipo de sensor específico) 
 * 
 */

public class TEMP_EXTERNA extends Sensor{
	
	private static final double minValor = -50;
	private static final double maxValor = 50;
	
	public TEMP_EXTERNA(Coordenadas coordenadas, GeneradorDatos generacionDatos, Granja granja){		
		super("TEMP_EXTERNA", minValor, maxValor, coordenadas, generacionDatos, granja);
		System.out.println("Creado Sensor TEMP_EXTERNA en las coordenadas: " + coordenadas.ToString());
	}
}
