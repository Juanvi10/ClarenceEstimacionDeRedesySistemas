package Controller;

import java.util.Map;
import javax.swing.DefaultListModel;
import Model.Sensor;
import Model.SensorModel;
import Model.UsuarioModel;
import View.Singleton;


public class SensorControl {

    
    private SensorModel sensorModel;
    private UsuarioModel usuarioModel;
    private Singleton singleton;

   
    public SensorControl(SensorModel sensorModel, UsuarioModel usuarioModel) {
        this.sensorModel = sensorModel;
        this.usuarioModel = usuarioModel;
        this.singleton = Singleton.getInstance();
        initController();
    }

    /**
     * Asocia los ActionListener directamente a los botones publicos de las vistas
     * siguiendo el patron MVC visto en clase (diapositiva 31).
     */
    private void initController() {
        // CAMBIO: Los listeners se enganchan directamente desde el controlador sobre los
        // componentes publicos de las vistas obtenidas del Singleton, en lugar de usar
        // metodos intermediarios add...Listener() en las clases View.

        // --- Navegacion desde el panel del Gestor ---
        singleton.getGestor().btnAnadirSensor.addActionListener(e -> abrirIntroducirSensor());
        singleton.getGestor().btnEliminarSensor.addActionListener(e -> abrirEliminarSensor());
        singleton.getGestor().btnListarSensores.addActionListener(e -> abrirListaSensores("Gestor"));

        // --- Pantalla IntroducirSensor (Instalacion de nuevo sensor) ---
        singleton.getIntroducirSensor().btnConfirmar.addActionListener(e -> instalarNuevoSensor());
        singleton.getIntroducirSensor().btnVolver.addActionListener(e -> {
            singleton.getIntroducirSensor().setVisible(false);
            singleton.getGestor().setVisible(true);
        });

        // --- Pantalla SensorAnadido ---
        singleton.getSensorAnadido().btnOk.addActionListener(e -> {
            // CAMBIO: Al pulsar OK se oculta SensorAnadido y se vuelve a mostrar Gestor,
            // completando correctamente el ciclo de instalacion de un nuevo sensor.
            singleton.getSensorAnadido().setVisible(false);
            singleton.getGestor().setVisible(true);
        });

        // --- Pantalla EliminarSensor (Desactivacion de sensor) ---
        singleton.getEliminarSensor().btnEliminar.addActionListener(e -> eliminarSensorSeleccionado());
        singleton.getEliminarSensor().btnVolver.addActionListener(e -> {
            singleton.getEliminarSensor().setVisible(false);
            singleton.getGestor().setVisible(true);
        });

        // --- Pantalla ListaSensores ---
        singleton.getListaSensores().btnVolver.addActionListener(e -> volverDesdeListaSensores());

        // --- Navegacion y acciones desde el panel del Operador ---
        singleton.getOperador().btnVerSensores.addActionListener(e -> abrirListaSensores("Operador"));
        singleton.getOperador().btnInfoLecturas.addActionListener(e -> {
            singleton.getOperador().setVisible(false);
            singleton.getInfoLecturas().setVisible(true);
        });
        singleton.getOperador().btnSuscribirse.addActionListener(e -> {
            singleton.getOperador().setVisible(false);
            singleton.getSuscribirseConfirmar().setVisible(true);
        });
        singleton.getOperador().btnDesvincular.addActionListener(e -> {
            singleton.getOperador().setVisible(false);
            singleton.getDesvincularSeguro().setVisible(true);
        });
        singleton.getOperador().btnAlertas.addActionListener(e -> {
            singleton.getOperador().setVisible(false);
            singleton.getReporteAlerta().setVisible(true);
        });

        // --- Pantallas secundarias del Operador (navegacion bidireccional) ---
        singleton.getInfoLecturas().btnVolver.addActionListener(e -> {
            singleton.getInfoLecturas().setVisible(false);
            singleton.getOperador().setVisible(true);
        });

        singleton.getSuscribirseConfirmar().btnConfirmar.addActionListener(e -> {
            singleton.getSuscribirseConfirmar().setVisible(false);
            singleton.getOperador().setVisible(true);
        });
        singleton.getSuscribirseConfirmar().btnCancelar.addActionListener(e -> {
            singleton.getSuscribirseConfirmar().setVisible(false);
            singleton.getOperador().setVisible(true);
        });

        singleton.getDesvincularSeguro().btnConfirmar.addActionListener(e -> {
            singleton.getDesvincularSeguro().setVisible(false);
            singleton.getOperador().setVisible(true);
        });
        singleton.getDesvincularSeguro().btnCancelar.addActionListener(e -> {
            singleton.getDesvincularSeguro().setVisible(false);
            singleton.getOperador().setVisible(true);
        });

        singleton.getReporteAlerta().btnMitigar.addActionListener(e -> {
            singleton.getReporteAlerta().setVisible(false);
            singleton.getReporteMitigacion().setVisible(true);
        });
        singleton.getReporteAlerta().btnVolver.addActionListener(e -> {
            singleton.getReporteAlerta().setVisible(false);
            singleton.getOperador().setVisible(true);
        });

        singleton.getReporteMitigacion().btnEnviar.addActionListener(e -> {
            singleton.getReporteMitigacion().setVisible(false);
            singleton.getOperador().setVisible(true);
        });
        singleton.getReporteMitigacion().btnVolver.addActionListener(e -> {
            singleton.getReporteMitigacion().setVisible(false);
            singleton.getReporteAlerta().setVisible(true);
        });
    }

    /**
     * Limpia los campos del formulario y muestra la pantalla para anadir un sensor.
     */
    private void abrirIntroducirSensor() {
        singleton.getIntroducirSensor().textFieldCoordX.setText("");
        singleton.getIntroducirSensor().textFieldCoordY.setText("");
        if (singleton.getIntroducirSensor().comboBoxTipo.getItemCount() > 0) {
            singleton.getIntroducirSensor().comboBoxTipo.setSelectedIndex(0);
        }
        singleton.getGestor().setVisible(false);
        singleton.getIntroducirSensor().setVisible(true);
    }

    /**
     * Valida los datos introducidos (tipo y coordenadas X, Y dentro de 150x15m),
     * registra el nuevo sensor en el modelo y muestra la confirmacion.
     */
    private void instalarNuevoSensor() {
        // CAMBIO: Se valida que las coordenadas sean numeros enteros dentro de las dimensiones
        // reales de la nave (150 x 15 metros) y se anade al HashMap del modelo. Antes fallaba
        // silenciosamente o no se registraba de forma consistente en el modelo.
        try {
            String tipo = (String) singleton.getIntroducirSensor().comboBoxTipo.getSelectedItem();
            String strX = singleton.getIntroducirSensor().textFieldCoordX.getText().trim();
            String strY = singleton.getIntroducirSensor().textFieldCoordY.getText().trim();

            if (tipo == null || tipo.isEmpty() || strX.isEmpty() || strY.isEmpty()) {
                mostrarError("Debe seleccionar un tipo de sensor e introducir ambas coordenadas (X, Y).");
                return;
            }

            int coordX = Integer.parseInt(strX);
            int coordY = Integer.parseInt(strY);

            if (coordX < 0 || coordX > 150 || coordY < 0 || coordY > 15) {
                mostrarError("Coordenadas fuera de rango. La nave mide 150m (X) x 15m (Y).");
                return;
            }

            Sensor nuevoSensor = new Sensor(tipo, coordX, coordY);
            sensorModel.addSensor(nuevoSensor);

            // Actualizamos el texto de confirmacion y cambiamos de pantalla
            singleton.getSensorAnadido().lblMensaje.setText(
                    "Sensor registrado con ID " + nuevoSensor.getId() + " (" + tipo + ")");
            singleton.getIntroducirSensor().setVisible(false);
            singleton.getSensorAnadido().setVisible(true);

        } catch (NumberFormatException ex) {
            mostrarError("Las coordenadas X e Y deben ser numeros enteros validos.");
        }
    }

    /**
     * Carga los sensores activos en la vista EliminarSensor y la hace visible.
     */
    private void abrirEliminarSensor() {
        actualizarComboEliminar();
        singleton.getGestor().setVisible(false);
        singleton.getEliminarSensor().setVisible(true);
    }

    /**
     * Rellena el desplegable de sensores disponibles para eliminar.
     */
    private void actualizarComboEliminar() {
        singleton.getEliminarSensor().comboBoxSensores.removeAllItems();
        for (Map.Entry<Integer, Sensor> entry : sensorModel.getBD().entrySet()) {
            singleton.getEliminarSensor().comboBoxSensores.addItem(entry.getValue().toString());
        }
    }

    /**
     * Desactiva/elimina del modelo el sensor seleccionado en EliminarSensor.
     */
    private void eliminarSensorSeleccionado() {
        String seleccionado = (String) singleton.getEliminarSensor().comboBoxSensores.getSelectedItem();
        if (seleccionado == null) {
            mostrarError("No hay ningun sensor seleccionado para eliminar.");
            return;
        }
        try {
            // Extraemos el ID del formato "ID: X | Tipo: ..."
            String parteId = seleccionado.split("\\|")[0].replace("ID:", "").trim();
            int id = Integer.parseInt(parteId);
            if (sensorModel.removeSensor(id)) {
                actualizarComboEliminar();
                singleton.getEliminarSensor().setVisible(false);
                singleton.getGestor().setVisible(true);
            } else {
                mostrarError("No se pudo encontrar el sensor con ID " + id);
            }
        } catch (Exception ex) {
            mostrarError("Error al procesar el identificador del sensor.");
        }
    }

    /**
     * Carga los sensores activos en la lista de ListaSensores y abre la pantalla.
     *
     * @param origen Rol desde el que se abre ("Gestor" u "Operador").
     */
    private void abrirListaSensores(String origen) {
        DefaultListModel<String> listModel = new DefaultListModel<String>();
        for (Sensor s : sensorModel.getBD().values()) {
            listModel.addElement(s.toString());
        }
        singleton.getListaSensores().listSensores.setModel(listModel);

        if ("Gestor".equalsIgnoreCase(origen)) {
            singleton.getGestor().setVisible(false);
        } else {
            singleton.getOperador().setVisible(false);
        }
        singleton.getListaSensores().setVisible(true);
    }

    /**
     * Regresa desde ListaSensores al panel correspondiente segun el rol del usuario activo.
     */
    private void volverDesdeListaSensores() {
        singleton.getListaSensores().setVisible(false);
        if (usuarioModel.getUsuarioActivo() != null
                && "Gestor".equalsIgnoreCase(usuarioModel.getUsuarioActivo().getRol())) {
            singleton.getGestor().setVisible(true);
        } else {
            singleton.getOperador().setVisible(true);
        }
    }

    /**
     * Muestra la ventana de error con un mensaje descriptivo.
     *
     * @param mensaje Texto explicativo del error.
     */
    private void mostrarError(String mensaje) {
        singleton.getPantallaError().lblError.setText(mensaje);
        singleton.getPantallaError().setVisible(true);
    }
}