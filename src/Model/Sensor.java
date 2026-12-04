package Model;


public class Sensor {

	private int id;
	private String tipo;
	private int coordX;
	private int coordY;

	
	public Sensor(String tipo, int coordX, int coordY) {
		this.tipo = tipo;
		this.coordX = coordX;
		this.coordY = coordY;
	}

	
	public Sensor(int id, String tipo, int coordX, int coordY) {
		this.id = id;
		this.tipo = tipo;
		this.coordX = coordX;
		this.coordY = coordY;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getCoordX() {
		return coordX;
	}

	public void setCoordX(int coordX) {
		this.coordX = coordX;
	}

	public int getCoordY() {
		return coordY;
	}

	public void setCoordY(int coordY) {
		this.coordY = coordY;
	}

	@Override
	public String toString() {
		return "ID: " + id + " | Tipo: " + tipo + " | Ubicacion: (" + coordX + ", " + coordY + ")";
	}
}