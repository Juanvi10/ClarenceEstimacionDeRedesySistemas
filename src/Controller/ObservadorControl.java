package Controller;

import Model.HistorialAnomalias;
import Model.InscripcionOperadoresModel;
import Model.ReporteMitigacionTexto;
import Model.SensorModel;
import Model.TrazaSesion;
import Model.UsuarioModel;
import View.Singleton;
import granjaApp.Granja;
import observadores.OperarioObservador;
import simuladorSensores.ControladorSimulacion;

/**
 * Engancha la fase 3 a las pantallas que la fase 2 ya tiene, pero que hoy
 * solo abren y cierran ventanas: suscripcion, desvinculacion, alertas y mitigacion.
 * Tambien arranca el simulador y, en el logout del operario, guarda
 * operadoresSensores y el fichero con su login.
 * No sustituye a UsuarioControl ni a SensorControl.
 */
public class ObservadorControl {

	private InscripcionOperadoresModel inscripciones;
	private SensorModel sensorModel;
	private UsuarioModel usuarioModel;
	private Granja granja;
	private ControladorSimulacion simulacion;
	private OperarioObservador operarioActivo;
	private HistorialAnomalias historial;
	private TrazaSesion traza;
	private ReporteMitigacionTexto reporte;
	private Singleton singleton;

	public ObservadorControl(SensorModel sensorModel, UsuarioModel usuarioModel) {
		// TODO: guardar modelos, crear InscripcionOperadoresModel, Granja,
		// ControladorSimulacion, TrazaSesion y ReporteMitigacionTexto.
		// Leer las gestiones de los sensores que SensorModel ya recupero de sensoresGranja.
		// Enganchar los listeners de abajo a los botones del Singleton.
		// Main tendra que hacer: new ObservadorControl(sensorModel, usuarioModel);
	}

	/**
	 * Rellena el combo de SuscribirseConfirmar con los sensores activos
	 * y, al pulsar Confirmar, inscribe al operario logueado en ese sujeto.
	 */
	public void confirmarSuscripcion() {
		// TODO: leer el sensor elegido, inscripciones.suscribir(login, id),
		// gestion.inscribir(operarioActivo) y registrar la accion en la traza.
	}

	/**
	 * Al confirmar DesvincularSeguro, saca al operario de ese sujeto.
	 */
	public void confirmarDesvinculacion() {
		// TODO: inscripciones.desuscribir(login, id) y gestion.borrar(operarioActivo).
	}

	/**
	 * Vuelca las anomalias recibidas en ReporteAlerta.textAreaAlertas.
	 */
	public void mostrarAlertas() {
		// TODO: recorrer operarioActivo.getAnomaliasRecibidas() y pintar cada
		// MedidaAnomala.formatearLinea() en el area de texto.
	}

	/**
	 * Lee tiempo y accion de ReporteMitigacion y genera la frase obligatoria.
	 */
	public void registrarMitigacion() {
		// TODO: reporte.formatear(...) con el nombre del operario, el id y las
		// coordenadas del sensor de la alerta. Mostrar el texto y anotarlo en la traza.
	}

	/**
	 * Pone en marcha un hilo de simulacion por cada sensor activo.
	 * El ejemplo de la asignatura esta en MainSimuladorSensores:
	 * controlador.aniadirSensor(TipoSensor, x, y, new GeneracionRandom(), granja).
	 * La temperatura interna puede usar GeneracionLectura("valoresTemp_INT_1.txt").
	 */
	public void arrancarSimulacion() {
		// TODO: por cada Sensor de sensorModel.getBD(), elegir TipoSensor segun su tipo,
		// crear un GeneradorDatos y llamar a simulacion.aniadirSensor(..., granja).
	}

	/**
	 * Parar el hilo del simulador cuando el gestor desactiva un sensor.
	 */
	public void detenerSensorSimulado(int idSensorSimulador) {
		// TODO: simulacion.eliminarSensor(idSensorSimulador) y granja.eliminarGestion.
	}

	/**
	 * Llamar desde el logout cuando el usuario activo es Operador,
	 * ademas de usuarioModel.dump() y sensorModel.dump() que ya hace la fase 2.
	 */
	public void alCerrarSesionOperario() {
		// TODO: inscripciones.dump(), historial.guardarEnFichero() con nombre = login,
		// traza.cerrar() y olvidar operarioActivo.
	}
}
