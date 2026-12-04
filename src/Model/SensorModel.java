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


public class SensorModel {

	
	private HashMap<Integer, Sensor> sensoresBD;
	private int key = 0;
	private final String nombreFichero = "sensoresGranja";

	
	public SensorModel() {
		sensoresBD = new HashMap<Integer, Sensor>();
		recoverBD();
	}

	
	public void addSensor(Sensor sensor) {
		
		key++;
		sensor.setId(key);
		sensoresBD.put(key, sensor);
	}

	
	public boolean removeSensor(Integer clave) {
		return sensoresBD.remove(clave) != null;
	}

	
	public Sensor getSensor(Integer clave) {
		return sensoresBD.get(clave);
	}

	
	public HashMap<Integer, Sensor> getBD() {
		return sensoresBD;
	}

	
	public void dump() {
		
		FileWriter fichero = null;
		PrintWriter pw = null;
		try {
			fichero = new FileWriter(nombreFichero);
			pw = new PrintWriter(fichero);
			for (Map.Entry<Integer, Sensor> entradaTabla : sensoresBD.entrySet()) {
				Sensor sensor = entradaTabla.getValue();
				pw.println(sensor.getId() + "\t" + sensor.getTipo() + "\t" + sensor.getCoordX() + "\t"
						+ sensor.getCoordY());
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
					if (pieces.length == 4) {
						int id = Integer.parseInt(pieces[0]);
						String tipo = pieces[1];
						int x = Integer.parseInt(pieces[2]);
						int y = Integer.parseInt(pieces[3]);
						Sensor s = new Sensor(id, tipo, x, y);
						sensoresBD.put(id, s);
						if (id > key) {
							key = id;
						}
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