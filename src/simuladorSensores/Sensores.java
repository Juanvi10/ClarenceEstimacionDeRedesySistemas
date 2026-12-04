package simuladorSensores;

import java.util.HashMap;
import java.util.Map;

import simuladorSensores.sensores.Sensor;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: Sensores (Clase que gestiona los sensores de la granja) 
 * 
 * FUNCIONALIDAD:
 *       (1) Gestiona la estructura de datos que agrupa a todos los sensores de la granja 
 *          
 *       (2) Permite al desarrollador obtener información acerca del conjunto de sensores (toString())
 *       
 */

public class Sensores {
	private Map<Integer, Sensor> tablaDeSensores;
	
	/**
	 * Implementación de una tabla con todos los sensores
	 */
	public Sensores(){
		tablaDeSensores = new HashMap<Integer, Sensor>();
	}
	
	/**
	 * 
	 * @param sensor: añadir Sensor a la tabla de Sensores
	 */
	public void aniadirSensor(Sensor sensor) {
		int idSensor = sensor.getId();
		tablaDeSensores.put(idSensor, sensor);	
	}
	
	/**
	 * 
	 * @param idSensor: se elimina de la tabla de sensores el sensor con identificador id
	 * @return
	 */
	public Sensor eliminarSensor(int idSensor) {
		Sensor sensor = tablaDeSensores.get(idSensor);
		tablaDeSensores.remove(idSensor);  
		return sensor;
	}
	
	public Map<Integer, Sensor> getTablaDeSensores(){
		return tablaDeSensores;
	}
	
	public String ToString() {
		String s = "\nTabla actual de Sensores: <TipoSensor>_<Identificacion>_<CoordenadaX>_<CoordenadaY>"
				+ " \n===== ====== == ========  =========================================================\n";
		
		for(Map.Entry<Integer, Sensor> entradaTabla:tablaDeSensores.entrySet()){    
	        int clave       = entradaTabla.getKey();  
	        Sensor sensor   = entradaTabla.getValue();  
	        
	        s += sensor.toString() + "\n";
	    } 	
		return s;
	}
}
