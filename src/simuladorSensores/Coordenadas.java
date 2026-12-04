package simuladorSensores;

/**
 * @author: María Blanca Ibáñez
 * 
 * CLASE: Coordenadas (Clase que permite almacenar la ubicación un sensor) 
 * 
 * FUNCIONALIDADES:
 * 		(1) Gestiona la información relacionada a la ubicación de un sensor
 * 			(a) Determina si una posición es o no válida según el tamaño de la Granja Avícola.
 * 			(b) Almacena posición válida utilizando dos dimensiones.
 * 			(c) Permite recuperar la ubicación de un sensor.
 * 
 * 		(2) Permite al desarrollador obtener información acerca de la ubicación del sensor (toString())
 * 
 */

public class Coordenadas {
	
	private int x;
	private int y;
	
	/**
	 * 
	 * @param x: coordenada x del sensor; no se verifica que la coordenada esté en el rango que le corresponde al sensor
	 * @param y: coordenada y del sensor; no se verifica que la coordenada esté en el rango que le corresponde al sensor
	 */
	Coordenadas (int x, int y){	
		this.x = x;	
		this.y = y;
	}
	
	public String ToString() {
		return x + "_" + y;
	}
	
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	public String toString() {
		return "<" + x + "," + y + ">";
	}
	
}
