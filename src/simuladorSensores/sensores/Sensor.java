package simuladorSensores.sensores;

import java.text.DecimalFormat;

import granjaApp.Granja;
import simuladorSensores.Coordenadas;
import simuladorSensores.estrategiasGeneracionDatos.GeneradorDatos;

/**
 * @author: Marta Blanca Ibï¿½ï¿½ez
 * 
 * CLASE: Sensor (Clase base, de ella derivan clases que representan sensores diferentes tales como CO2, NH3...) 
 * 
 * FUNCIONALIDAD:
 *       (1) Gestiona la informaciï¿½n inherente al sensor: 
 *       		nombre, identificador ï¿½nico, valores min y mï¿½ximos que lee, coordenadas en las que estï¿½ ubicado,...
 *       
 *       (2) Simula el comportamiento del sensor: 
 *       		Cada sensor trabaja de manera independiente al resto de los sensores (implementaciï¿½n: Thread -hilo-)
 *       		 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 	
 *       		Produce la cantidad de datos indicada en numIteraciones
 *       		 dentro de un rango: [minValor,maxValor]  
 *       		 utilizando la estrategia de generaciï¿½n de datos que se le ha asignado: generacionDatos
 *       		 entre medida y medida hay un tiempoDeEspera
 *       
 *       		Envï¿½a cada dato generado a la aplicaciï¿½n que gestiona la Granja Avï¿½cola: granja
 *       
 *       (3) Permite al desarrollador obtener informaciï¿½n acerca de las caracterï¿½sticas del sensor (toString())
 *       
 */

public class Sensor implements Runnable{
	protected String             nombre;
	protected int         		 idSensor;
	protected double             minValor; 
	protected double             maxValor;
	protected Coordenadas        coordenadas;
	protected GeneradorDatos     generacionDatos;
	protected Granja  		     granja;
	
	private Thread              hilo;
	private static final int    numIteraciones = 100000;
	private static final int    tiempoDeEspera = 20;
	private static int          id             = 0;
	private boolean             sensorVivo     = true;
	
	Sensor(String tipo, double minValor, double maxValor, Coordenadas coordenadas, GeneradorDatos generacionDatos,  Granja granja){
		this.nombre = tipo + "_" + id + "_" + coordenadas.getX() + "_" + coordenadas.getY();
		
		idSensor = id;
		id++;
		
		this.minValor = minValor;
		this.maxValor = maxValor;
		
		this.coordenadas     = coordenadas;
		this.generacionDatos = generacionDatos;
		this.granja          = granja;
		
		generacionDatos.observarIntervalo(this.nombre, this.minValor, this.maxValor);

	}
	
	public String getNombre() {
		return nombre;
	}
	
	public int getId() {
		return idSensor;
	}
	
	public double getMinValor(){
		return minValor;
	}
	
	public double getMaxValor(){
		return maxValor;
	}
	
	public Coordenadas getCoordenadas() {
		return coordenadas;
	}
	
	public void start () {	      
	      if (hilo == null) {
	         hilo = new Thread (this, nombre);
	         hilo.start ();
	      }
	}
	
	public void run(){		
		for (int i = 0; sensorVivo && (i < numIteraciones); i++){
			granja.recibirDato(this, generacionDatos.generarNuevaMedida());		
			try {
				Thread.sleep(tiempoDeEspera); // El prï¿½ximo valor lo genera en 20 milisegundos
			} catch (InterruptedException e) { }
	   }
	}
	
	public void matarSensor() {
		sensorVivo = false;
	}
	
	public String toString(){
		return String.format("%-25s",nombre) + 
				" capaz de medir de: " + 
				String.format("%10.4f",minValor) + " a:" + String.format("%10.4f",maxValor);
	}
}
