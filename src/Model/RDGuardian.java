package Model;

/**
 * Comprueba si una lectura cumple el Real Decreto 692/2010.
 * Los umbrales que usa la practica de observador de la asignatura son:
 * CO2: no superar 3000 ppm.
 * NH3: no superar 20 ppm.
 * Temperatura: si la exterior, a la sombra, supera 30 C, la interior no debe
 * excederla en mas de 3 C.
 * Humedad: si la exterior es inferior a 10 C, la humedad relativa media
 * dentro del gallinero no debe superar el 70 %.
 * Si aun no hay lectura de referencia, la practica trata Double.MIN_VALUE como
 * "el sistema acaba de arrancar" y da la medida por valida.
 * En GranjaAvicola_Observador3 ya hay una clase con estos metodos escritos;
 * aqui se dejan vacios para implementarlos en la fase final.
 */
public class RDGuardian {

	/**
	 * @return true si el CO2 medido cumple el decreto
	 */
	public static boolean verificarCO2(double ppmMedido) {
		// TODO: cumplir si ppmMedido <= 3000.
		return false;
	}

	/**
	 * @return true si el NH3 medido cumple el decreto
	 */
	public static boolean verificarNH3(double ppmMedido) {
		// TODO: cumplir si ppmMedido <= 20.
		return false;
	}

	/**
	 * @return true si la relacion interior/exterior cumple el decreto
	 */
	public static boolean verificarTemperatura(double tmpExterior, double tmpInterior) {
		// TODO: si algun valor es Double.MIN_VALUE, devolver true.
		// Si tmpExterior > 30, es anomalia cuando (tmpInterior - tmpExterior) > 3.
		return false;
	}

	/**
	 * @return true si la humedad cumple el decreto dado la temperatura exterior
	 */
	public static boolean verificarHumedad(double tmpExterior, double humedad) {
		// TODO: si algun valor es Double.MIN_VALUE, devolver true.
		// Si tmpExterior < 10, es anomalia cuando humedad > 70.
		return false;
	}
}
