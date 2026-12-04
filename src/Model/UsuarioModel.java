package Model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class UsuarioModel {

	private HashMap<String, Usuario> usuariosBD;
	private Usuario usuarioActivo;
	private final String nombreFichero = "usuariosGranja";

	
	public UsuarioModel() {
		usuariosBD = new HashMap<String, Usuario>();
		recoverBD();
	}

	
	public boolean addUsuario(Usuario usuario) {
		if (usuariosBD.containsKey(usuario.getLoginName())) {
			return false;
		}
		if ("Gestor".equalsIgnoreCase(usuario.getRol()) && existeGestor()) {
			return false;
		}
		usuariosBD.put(usuario.getLoginName(), usuario);
		return true;
	}

	
	public boolean existeGestor() {
		for (Usuario u : usuariosBD.values()) {
			if ("Gestor".equalsIgnoreCase(u.getRol())) {
				return true;
			}
		}
		return false;
	}

	
	public Usuario getUsuario(String loginName) {
		return usuariosBD.get(loginName);
	}

	
	public boolean removeUsuario(String loginName) {
		return usuariosBD.remove(loginName) != null;
	}

	public HashMap<String, Usuario> getBD() {
		return usuariosBD;
	}

	public Usuario getUsuarioActivo() {
		return usuarioActivo;
	}

	public void setUsuarioActivo(Usuario usuarioActivo) {
		this.usuarioActivo = usuarioActivo;
	}

	
	public void dump() {
		FileWriter fichero = null;
		PrintWriter pw = null;
		try {
			fichero = new FileWriter(nombreFichero);
			pw = new PrintWriter(fichero);
			for (Map.Entry<String, Usuario> entradaTabla : usuariosBD.entrySet()) {
				Usuario u = entradaTabla.getValue();
				pw.println(u.getLoginName() + "\t" + u.getPassword() + "\t" + u.getRol());
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (fichero != null) {
					fichero.close();
				}
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
	}

	
	public void recoverBD() {
		File archivo = new File(nombreFichero);
		if (!archivo.exists()) {
			return;
		}
		try (FileReader fr = new FileReader(archivo); Scanner scanner = new Scanner(fr)) {
			while (scanner.hasNextLine()) {
				String data = scanner.nextLine().trim();
				if (!data.isEmpty()) {
					String[] pieces = data.split("\t");
					if (pieces.length == 3) {
						usuariosBD.put(pieces[0], new Usuario(pieces[0], pieces[1], pieces[2]));
					}
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}