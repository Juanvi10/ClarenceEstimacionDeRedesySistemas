package simuladorSensores.sensores;

import granjaApp.Granja;
import simuladorSensores.Coordenadas;
import simuladorSensores.estrategiasGeneracionDatos.GeneradorDatos;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: NH3 (Clase que representa un tipo de sensor específico) 
 * 
 */

public class NH3 extends Sensor{
	private static final double minValor = 0;
	private static final double maxValor = 100;
	
	public NH3(Coordenadas coordenadas, GeneradorDatos generacionDatos, Granja granja){
		super("NH3", minValor, maxValor, coordenadas, generacionDatos, granja);
		System.out.println("Creado Sensor NH3 en las coordenadas: " + coordenadas.ToString());
	}
}
