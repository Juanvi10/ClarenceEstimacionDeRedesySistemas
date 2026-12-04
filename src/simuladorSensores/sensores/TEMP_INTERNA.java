package simuladorSensores.sensores;

import granjaApp.Granja;
import simuladorSensores.Coordenadas;
import simuladorSensores.estrategiasGeneracionDatos.GeneradorDatos;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: TEMP_INTERNA (Clase que representa un tipo de sensor específico) 
 * 
 */

public class TEMP_INTERNA extends Sensor{
	
	private static final double minValor = -10;
	private static final double maxValor = 50;
	
	public TEMP_INTERNA(Coordenadas coordenadas, GeneradorDatos generacionDatos, Granja granja){		
		super("TEMP_INTERNA", minValor, maxValor, coordenadas, generacionDatos, granja);
		System.out.println("Creado Sensor TEMP_INTERNA en las coordenadas: " + coordenadas.ToString());
	}
}
