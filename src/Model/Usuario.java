package Model;


public class Usuario {

	private String loginName;
	private String password;
	private String rol;

	
	public Usuario(String loginName, String password, String rol) {
		this.loginName = loginName;
		this.password = password;
		this.rol = rol;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	}

	@Override
	public String toString() {
		return loginName + " (" + rol + ")";
	}
}