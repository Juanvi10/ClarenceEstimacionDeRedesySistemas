package Model;

/**
 * Construye la frase de mitigacion que exige el enunciado:
 * [Nombre_Operador] se encargara de resolver el problema del Sensor [ID_Sensor]
 * ubicado en Lugar [Coordenadas X,Y].
 */
public class ReporteMitigacionTexto {

	public ReporteMitigacionTexto() {
		// TODO: no necesita estado. El constructor puede quedar vacio.
	}

	/**
	 * @param tiempoMinutos lo que el operario escribe en ReporteMitigacion;
	 *        el enunciado no lo mete en la frase obligatoria, pero conviene guardarlo
	 *        en la traza o al final de la linea.
	 */
	public String formatear(String nombreOperador, int idSensor, int coordX, int coordY, String tiempoMinutos) {
		// TODO: devolver la frase con el formato del enunciado.
		return null;
	}
}
