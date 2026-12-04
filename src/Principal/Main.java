package Principal;

import java.awt.EventQueue;
import Controller.SensorControl;
import Controller.UsuarioControl;
import Model.SensorModel;
import Model.UsuarioModel;
import View.*;

/**
 * Clase principal que inicia la aplicacion MiGranjaAvicola siguiendo el patron
 * MVC y registrando las vistas en la instancia unica de Singleton.
 */
public class Main {

	/**
	 * Punto de entrada de la aplicacion.
	 *
	 * @param args Argumentos de linea de comandos.
	 */
	public static void main(String[] args) {
		// CAMBIO: Se obtiene la instancia unica de Singleton al inicio, tal como indica
		// la
		// diapositiva 50 de clase. Antes Main llamaba a getters/setters sobre los
		// controladores
		// sin instanciar un Singleton.
		Singleton singleton = Singleton.getInstance();

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					// CAMBIO: Instanciacion de los modelos que cargan automaticamente los datos
					// persistentes.
					UsuarioModel usuarioModel = new UsuarioModel();
					SensorModel sensorModel = new SensorModel();

					// CAMBIO: Se instancian todas las vistas una unica vez y se guardan en el
					// Singleton
					// en lugar de pasarlas mediante setters a los controladores.
					singleton.setBienvenida(new Bienvenida());
					singleton.setLogin(new Login());
					singleton.setRegistro(new Registro());
					singleton.setRecuperar(new Recuperar());
					singleton.setGestor(new Gestor());
					singleton.setOperador(new Operador());
					singleton.setIntroducirSensor(new IntroducirSensor());
					singleton.setSensorAnadido(new SensorAnadido());
					singleton.setEliminarSensor(new EliminarSensor());
					singleton.setListaSensores(new ListaSensores());
					singleton.setInfoLecturas(new InfoLecturas());
					singleton.setSuscribirseConfirmar(new SuscribirseConfirmar());
					singleton.setDesvincularSeguro(new DesvincularSeguro());
					singleton.setReporteAlerta(new ReporteAlerta());
					singleton.setReporteMitigacion(new ReporteMitigacion());
					singleton.setSelectorModo(new SelectorModo());
					singleton.setEliminarUsuario(new EliminarUsuario());
					singleton.setPantallaError(new PantallaError());

					// CAMBIO: Los controladores se instancian con 'new' como clases normales (no
					// Singletons)
					// recibiendo los modelos y enganchando ellos mismos los listeners a las vistas
					// del Singleton.
					new UsuarioControl(usuarioModel, sensorModel);
					new SensorControl(sensorModel, usuarioModel);

					// CAMBIO: Se hace visible la ventana inicial directamente desde el Singleton.
					singleton.getBienvenida().setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}