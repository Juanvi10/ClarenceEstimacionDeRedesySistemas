package Controller;

import Model.SensorModel;
import Model.Usuario;
import Model.UsuarioModel;
import View.Singleton;

/**
 * Controlador encargado del ciclo de vida de los usuarios y la navegacion
 * principal: bienvenida, registro con validacion, login, recuperacion de
 * contrasena, baja de usuario y cierre de sesion seguro (logout con volcado a
 * ficheros).
 */
public class UsuarioControl {

	
	private UsuarioModel usuarioModel;
	private SensorModel sensorModel;
	private Singleton singleton;

	/**
	 * Constructor del controlador de usuarios.
	 *
	 * @param usuarioModel Modelo de usuarios.
	 * @param sensorModel  Modelo de sensores (necesario para guardar su
	 *                     persistencia en Logout).
	 */
	public UsuarioControl(UsuarioModel usuarioModel, SensorModel sensorModel) {
		this.usuarioModel = usuarioModel;
		this.sensorModel = sensorModel;
		this.singleton = Singleton.getInstance();
		initController();
	}

	/**
	 * Engancha los ActionListener directamente sobre los componentes publicos de
	 * las vistas registradas en el Singleton.
	 */
	private void initController() {
		// --- Pantalla Bienvenida ---
		singleton.getBienvenida().btnLogin.addActionListener(e -> {
			limpiarCamposLogin();
			singleton.getBienvenida().setVisible(false);
			singleton.getLogin().setVisible(true);
		});
		singleton.getBienvenida().btnRegistro.addActionListener(e -> {
			limpiarCamposRegistro();
			singleton.getBienvenida().setVisible(false);
			singleton.getRegistro().setVisible(true);
		});

		// --- Pantalla Registro ---
		singleton.getRegistro().btnRegistrar.addActionListener(e -> registrarUsuario());
		singleton.getRegistro().btnVolver.addActionListener(e -> {
			singleton.getRegistro().setVisible(false);
			singleton.getBienvenida().setVisible(true);
		});

		// --- Pantalla Login ---
		singleton.getLogin().btnContinuar.addActionListener(e -> iniciarSesion());
		singleton.getLogin().btnRecuperar.addActionListener(e -> {
			singleton.getRecuperar().textFieldUsuario.setText("");
			singleton.getRecuperar().lblContrasenaRecuperada.setText("");
			singleton.getLogin().setVisible(false);
			singleton.getRecuperar().setVisible(true);
		});
		singleton.getLogin().btnVolver.addActionListener(e -> {
			singleton.getLogin().setVisible(false);
			singleton.getBienvenida().setVisible(true);
		});

		// --- Pantalla Recuperar Contrasena ---
		singleton.getRecuperar().btnBuscar.addActionListener(e -> recuperarContrasena());
		singleton.getRecuperar().btnVolver.addActionListener(e -> {
			singleton.getRecuperar().setVisible(false);
			singleton.getLogin().setVisible(true);
		});

		// --- Pantalla SelectorModo (si el usuario navega por selector) ---
		singleton.getSelectorModo().btnGestor.addActionListener(e -> {
			singleton.getSelectorModo().setVisible(false);
			singleton.getGestor().setVisible(true);
		});
		singleton.getSelectorModo().btnOperador.addActionListener(e -> {
			singleton.getSelectorModo().setVisible(false);
			singleton.getOperador().setVisible(true);
		});
		singleton.getSelectorModo().btnVolver.addActionListener(e -> cerrarSesionSeguro());

		// --- Dar de baja usuario (desde Gestor u Operador) ---
		singleton.getGestor().btnEliminarUsuario.addActionListener(e -> abrirConfirmacionBaja());
		singleton.getOperador().btnEliminarUsuario.addActionListener(e -> abrirConfirmacionBaja());

		singleton.getEliminarUsuario().btnConfirmar.addActionListener(e -> confirmarBajaUsuario());
		singleton.getEliminarUsuario().btnCancelar.addActionListener(e -> cancelarBajaUsuario());

		// --- Cierre de sesion seguro (Logout) ---
		// CAMBIO: Al pulsar Salir/Logout tanto en Gestor como en Operador se ejecutan
		// usuarioModel.dump() y sensorModel.dump() para garantizar que tanto los
		// usuarios
		// como los sensores instalados/desactivados queden guardados permanentemente en
		// fichero.
		singleton.getGestor().btnSalir.addActionListener(e -> cerrarSesionSeguro());
		singleton.getOperador().btnSalir.addActionListener(e -> cerrarSesionSeguro());

		// --- Pantalla Error ---
		singleton.getPantallaError().btnOk.addActionListener(e -> {
			singleton.getPantallaError().setVisible(false);
		});
	}

	/**
	 * Valida las reglas de credenciales del enunciado y registra un nuevo usuario.
	 */
	private void registrarUsuario() {
		String login = singleton.getRegistro().textFieldUsuario.getText().trim();
		String pass1 = new String(singleton.getRegistro().passwordField.getPassword());
		String pass2 = new String(singleton.getRegistro().passwordFieldConfirmar.getPassword());
		String rol = (String) singleton.getRegistro().comboBoxRol.getSelectedItem();

		if (!validarLoginName(login)) {
			mostrarError("Login invalido: max. 6 caracteres alfanumericos y debe empezar por letra.");
			return;
		}
		if (!validarPassword(pass1)) {
			mostrarError("Contrasena invalida: max. 6 caracteres, al menos 2 digitos (letras, digitos, '.' o '_').");
			return;
		}
		if (!pass1.equals(pass2)) {
			mostrarError("Las contrasenas introducidas no coinciden.");
			return;
		}
		if ("Gestor".equalsIgnoreCase(rol) && usuarioModel.existeGestor()) {
			mostrarError("Ya existe un usuario con rol Gestor registrado en el sistema.");
			return;
		}

		Usuario nuevo = new Usuario(login, pass1, rol);
		if (usuarioModel.addUsuario(nuevo)) {
			singleton.getRegistro().setVisible(false);
			limpiarCamposLogin();
			singleton.getLogin().setVisible(true);
		} else {
			mostrarError("El nombre de usuario '" + login + "' ya esta en uso.");
		}
	}

	/**
	 * Comprueba las credenciales en el Login y redirige a la pantalla del rol
	 * correspondiente.
	 */
	private void iniciarSesion() {
		String login = singleton.getLogin().textFieldUsuario.getText().trim();
		String pass = new String(singleton.getLogin().passwordField.getPassword());

		Usuario u = usuarioModel.getUsuario(login);
		if (u == null || !u.getPassword().equals(pass)) {
			mostrarError("Usuario o contrasena incorrectos.");
			return;
		}

		usuarioModel.setUsuarioActivo(u);
		singleton.getLogin().setVisible(false);

		if ("Gestor".equalsIgnoreCase(u.getRol())) {
			singleton.getGestor().setVisible(true);
		} else {
			singleton.getOperador().setVisible(true);
		}
	}

	/**
	 * Busca un usuario por su loginName y muestra su contrasena en la vista
	 * Recuperar.
	 */
	private void recuperarContrasena() {
		String login = singleton.getRecuperar().textFieldUsuario.getText().trim();
		Usuario u = usuarioModel.getUsuario(login);
		if (u == null) {
			mostrarError("No existe ningun usuario registrado con ese nombre.");
		} else {
			singleton.getRecuperar().lblContrasenaRecuperada.setText("Su contrasena es: " + u.getPassword());
		}
	}

	/**
	 * Abre la pantalla de confirmacion de baja de cuenta.
	 */
	private void abrirConfirmacionBaja() {
		singleton.getGestor().setVisible(false);
		singleton.getOperador().setVisible(false);
		singleton.getEliminarUsuario().setVisible(true);
	}

	/**
	 * Elimina definitivamente la cuenta del usuario activo y vuelve a Bienvenida.
	 */
	private void confirmarBajaUsuario() {
		Usuario activo = usuarioModel.getUsuarioActivo();
		if (activo != null) {
			usuarioModel.removeUsuario(activo.getLoginName());
			usuarioModel.setUsuarioActivo(null);
			usuarioModel.dump();
		}
		singleton.getEliminarUsuario().setVisible(false);
		singleton.getBienvenida().setVisible(true);
	}

	/**
	 * Cancela la baja de usuario y devuelve al panel correspondiente segun su rol.
	 */
	private void cancelarBajaUsuario() {
		singleton.getEliminarUsuario().setVisible(false);
		Usuario activo = usuarioModel.getUsuarioActivo();
		if (activo != null && "Gestor".equalsIgnoreCase(activo.getRol())) {
			singleton.getGestor().setVisible(true);
		} else {
			singleton.getOperador().setVisible(true);
		}
	}

	/**
	 * Realiza el cierre de sesion seguro volcando ambos HashMap a sus ficheros
	 * persistentes ("usuariosGranja" y "sensoresGranja") y volviendo a Bienvenida.
	 */
	private void cerrarSesionSeguro() {
		// CAMBIO: Persistencia obligatoria en Logout segun las especificaciones de la
		// Fase II.
		usuarioModel.dump();
		sensorModel.dump();
		usuarioModel.setUsuarioActivo(null);

		singleton.getGestor().setVisible(false);
		singleton.getOperador().setVisible(false);
		singleton.getSelectorModo().setVisible(false);
		singleton.getBienvenida().setVisible(true);
	}

	/**
	 * Valida que el login sea alfanumerico, maximo 6 caracteres y empiece por
	 * letra.
	 */
	private boolean validarLoginName(String login) {
		return login != null && login.matches("^[a-zA-Z][a-zA-Z0-9]{0,5}$");
	}

	/**
	 * Valida que la contrasena tenga maximo 6 caracteres permitidos y al menos 2
	 * digitos.
	 */
	private boolean validarPassword(String pass) {
		if (pass == null || pass.isEmpty() || pass.length() > 6) {
			return false;
		}
		if (!pass.matches("^[a-zA-Z0-9._]+$")) {
			return false;
		}
		int digitos = 0;
		for (char c : pass.toCharArray()) {
			if (Character.isDigit(c)) {
				digitos++;
			}
		}
		return digitos >= 2;
	}

	private void limpiarCamposLogin() {
		singleton.getLogin().textFieldUsuario.setText("");
		singleton.getLogin().passwordField.setText("");
	}

	private void limpiarCamposRegistro() {
		singleton.getRegistro().textFieldUsuario.setText("");
		singleton.getRegistro().passwordField.setText("");
		singleton.getRegistro().passwordFieldConfirmar.setText("");
	}

	private void mostrarError(String mensaje) {
		singleton.getPantallaError().lblError.setText(mensaje);
		singleton.getPantallaError().setVisible(true);
	}
}