package simuladorSensores;

import java.util.HashMap;

import java.util.Map;

import granjaApp.Granja;
import simuladorSensores.estrategiasGeneracionDatos.GeneradorDatos;
import simuladorSensores.sensores.CO2;
import simuladorSensores.sensores.HUMEDAD;
import simuladorSensores.sensores.NH3;
import simuladorSensores.sensores.Sensor;
import simuladorSensores.sensores.TEMP_EXTERNA;
import simuladorSensores.sensores.TEMP_INTERNA;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: ControladorSimulacion 
 * 
 * FUNCIONALIDAD:
 *       (1) Permite añadir un nuevo sensor a la granja
 *       
 *       (2) Permite eliminar un sensor de la granja
 *       
 */

public class ControladorSimulacion {
	
	private Sensores sensores;
	
    public ControladorSimulacion(){
		sensores = new Sensores();
	}

	public int aniadirSensor(TipoSensor tipoSensor, int x, int y, GeneradorDatos generacionDatos, Granja granja) {
		Coordenadas c;
		Sensor      sensor;
		
		c = new Coordenadas(x, y);
		sensor = creaSensor(tipoSensor, c, generacionDatos, granja);
		sensores.aniadirSensor(sensor);
		System.out.println(sensores.ToString());
		
		sensor.start(); // el sensor comienza a trabajar	
		return sensor.getId();
	}
	
	private Sensor creaSensor(TipoSensor tipoSensor, Coordenadas coordenadas, GeneradorDatos generacionDatos, Granja granja) {
		Sensor sensor = null;
		
		switch (tipoSensor){
			case CO2 			: sensor = new CO2(coordenadas, generacionDatos, granja); break;
			case NH3 			: sensor = new NH3(coordenadas, generacionDatos, granja); break;
			case TEMP_INTERNA 	: sensor = new TEMP_INTERNA(coordenadas, generacionDatos, granja); break;
			case TEMP_EXTERNA 	: sensor = new TEMP_EXTERNA(coordenadas, generacionDatos, granja); break;
			case HUMEDAD 		: sensor = new HUMEDAD(coordenadas, generacionDatos, granja); break;
		}
		
		return sensor;
	}
	
	public void eliminarSensor(int idSensor) {
		Sensor sensor = sensores.eliminarSensor(idSensor); 
		System.out.println(sensores.ToString());
		sensor.matarSensor();
	}
	
}
