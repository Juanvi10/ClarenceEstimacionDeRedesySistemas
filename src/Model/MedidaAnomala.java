package Model;

/**
 * Una lectura que un operario recibio y que incumple el Real Decreto.
 * Es la linea que acaba en el fichero con el nombre del login al hacer logout.
 */
public class MedidaAnomala {

	private int idSensor;
	private String tipo;
	private int coordX;
	private int coordY;
	private double valor;
	private String momento;

	public MedidaAnomala(int idSensor, String tipo, int coordX, int coordY, double valor, String momento) {
		// TODO: guardar todos los campos. momento es la fecha de DatoSensor.
	}

	public int getIdSensor() {
		// TODO: devolver idSensor.
		return 0;
	}

	public String getTipo() {
		// TODO: devolver tipo.
		return null;
	}

	public int getCoordX() {
		// TODO: devolver coordX.
		return 0;
	}

	public int getCoordY() {
		// TODO: devolver coordY.
		return 0;
	}

	public double getValor() {
		// TODO: devolver valor.
		return 0;
	}

	public String getMomento() {
		// TODO: devolver momento.
		return null;
	}

	/**
	 * Texto de una anomalia para el fichero del operario y para el area de alertas.
	 */
	public String formatearLinea() {
		// TODO: devolver una linea con sensor, tipo, coordenadas, valor y momento.
		return null;
	}
}
