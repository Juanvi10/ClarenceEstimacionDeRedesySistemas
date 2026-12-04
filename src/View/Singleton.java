package View;


public class Singleton {

	
	private static Singleton INSTANCE = null;

	
	private Bienvenida bienvenida;
	private Login login;
	private Registro registro;
	private Recuperar recuperar;
	private Gestor gestor;
	private Operador operador;
	private IntroducirSensor introducirSensor;
	private SensorAnadido sensorAnadido;
	private EliminarSensor eliminarSensor;
	private ListaSensores listaSensores;
	private InfoLecturas infoLecturas;
	private SuscribirseConfirmar suscribirseConfirmar;
	private DesvincularSeguro desvincularSeguro;
	private ReporteAlerta reporteAlerta;
	private ReporteMitigacion reporteMitigacion;
	private SelectorModo selectorModo;
	private EliminarUsuario eliminarUsuario;
	private PantallaError pantallaError;

	private Singleton() {
	}

	
	public static Singleton getInstance() {
		if (INSTANCE == null) {
			INSTANCE = new Singleton();
		}
		return INSTANCE;
	}

	
	public Bienvenida getBienvenida() {
		return bienvenida;
	}

	public void setBienvenida(Bienvenida bienvenida) {
		this.bienvenida = bienvenida;
	}

	public Login getLogin() {
		return login;
	}

	public void setLogin(Login login) {
		this.login = login;
	}

	public Registro getRegistro() {
		return registro;
	}

	public void setRegistro(Registro registro) {
		this.registro = registro;
	}

	public Recuperar getRecuperar() {
		return recuperar;
	}

	public void setRecuperar(Recuperar recuperar) {
		this.recuperar = recuperar;
	}

	public Gestor getGestor() {
		return gestor;
	}

	public void setGestor(Gestor gestor) {
		this.gestor = gestor;
	}

	public Operador getOperador() {
		return operador;
	}

	public void setOperador(Operador operador) {
		this.operador = operador;
	}

	public IntroducirSensor getIntroducirSensor() {
		return introducirSensor;
	}

	public void setIntroducirSensor(IntroducirSensor introducirSensor) {
		this.introducirSensor = introducirSensor;
	}

	public SensorAnadido getSensorAnadido() {
		return sensorAnadido;
	}

	public void setSensorAnadido(SensorAnadido sensorAnadido) {
		this.sensorAnadido = sensorAnadido;
	}

	public EliminarSensor getEliminarSensor() {
		return eliminarSensor;
	}

	public void setEliminarSensor(EliminarSensor eliminarSensor) {
		this.eliminarSensor = eliminarSensor;
	}

	public ListaSensores getListaSensores() {
		return listaSensores;
	}

	public void setListaSensores(ListaSensores listaSensores) {
		this.listaSensores = listaSensores;
	}

	public InfoLecturas getInfoLecturas() {
		return infoLecturas;
	}

	public void setInfoLecturas(InfoLecturas infoLecturas) {
		this.infoLecturas = infoLecturas;
	}

	public SuscribirseConfirmar getSuscribirseConfirmar() {
		return suscribirseConfirmar;
	}

	public void setSuscribirseConfirmar(SuscribirseConfirmar suscribirseConfirmar) {
		this.suscribirseConfirmar = suscribirseConfirmar;
	}

	public DesvincularSeguro getDesvincularSeguro() {
		return desvincularSeguro;
	}

	public void setDesvincularSeguro(DesvincularSeguro desvincularSeguro) {
		this.desvincularSeguro = desvincularSeguro;
	}

	public ReporteAlerta getReporteAlerta() {
		return reporteAlerta;
	}

	public void setReporteAlerta(ReporteAlerta reporteAlerta) {
		this.reporteAlerta = reporteAlerta;
	}

	public ReporteMitigacion getReporteMitigacion() {
		return reporteMitigacion;
	}

	public void setReporteMitigacion(ReporteMitigacion reporteMitigacion) {
		this.reporteMitigacion = reporteMitigacion;
	}

	public SelectorModo getSelectorModo() {
		return selectorModo;
	}

	public void setSelectorModo(SelectorModo selectorModo) {
		this.selectorModo = selectorModo;
	}

	public EliminarUsuario getEliminarUsuario() {
		return eliminarUsuario;
	}

	public void setEliminarUsuario(EliminarUsuario eliminarUsuario) {
		this.eliminarUsuario = eliminarUsuario;
	}

	public PantallaError getPantallaError() {
		return pantallaError;
	}

	public void setPantallaError(PantallaError pantallaError) {
		this.pantallaError = pantallaError;
	}
}