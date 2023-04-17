package gdp2.pv.service;

import gdp2.pv.model.Profil;

import java.io.*;
import java.util.*;


/** Service-Klasse Partnervermittlung zur Verwaltung und zum Matching von Profilen
 */ 
public class Partnervermittlung {
	
	private static final int MAX_PROFILE = 100;

	private Profil[] profile = new Profil[MAX_PROFILE];	//Array zum Speichern der Profile

	private int zaehler = 0;							//zaehler, um neue Profile an der richtigen Stelle abzulegen

	
	/** Nimmt ein Profil entgegen und traegt es in den Profil-Container ein.
      * @param profil Das zu speichernde Profil.
	 */ 
	/*
	public void profilEintragen(Profil profil) {
			
		if (zaehler >= profile.length - 1) 	//noch Platz vorhanden?
			return;							//wenn nein, Methode verlassen

			//Profil eintragen und danach zaehler inkrementieren
			profile[zaehler++] = profil;

	}
	*/


	public  void fillArray(Profil profil){
		int counter = 0;
		for (int i = 0; i < profile.length; i++){
			if (profile[i] == null){
				profile[i] = profil;
				break;
			}
			counter++;
			if (counter == 100){
				System.out.println("Kein Plagtz mehr für neue Profile");
			}
		}
	}




	
	/** Ermittelt das Profil mit der uebergebenen UUID, sofern vorhanden.
	  * @param uuid Die UUID des gesuchten Profils.
	  * @return Das Profil mit der uebergebenen UUID. null, falls UUID nicht existent.
	 */ 
	public Profil profilSuchen(UUID uuid) {
		//Profile maximal bis zum Ende durchlaufen
		for (Profil profil : profile) {
			if (profil != null && profil.getUUID().compareTo(uuid) == 0) {	//gefunden
				return profil;												//Profil zurueckgeben
			}
		} //for
		return null;	//nicht gefunden
	}
	

	/** Loescht das Profil mit der uebergebenen UUID, sofern vorhanden.
	  * @param uuid Die UUID des zu loeschenden Profils.
	  * @return true, falls Loeschen erfolgreich, sonst false.
	 */ 
	public boolean profilLoeschen(UUID uuid) {
		//Profile maximal bis zum Ende durchlaufen
		for (int i = 0; i < profile.length; i++) {
			if (profile[i] != null && profile[i].getUUID().compareTo(uuid) == 0) {	//gefunden
				profile[i] = null;		//loeschen
				return true;
			}
		} //for
		return false;	//nichts geloescht
	}
	

	/** Gibt eine Liste mit allen Profilen als String zurueck.
	 * @return Die Profile als String. null, falls keine Profile vorhanden
	 */ 
	public String gibProfileAlsString() {

		String profileText = "";

		//Jedes Profil zum Rueckgabestring hinzufuegen
		//alternative Implementierung der Methode:
		int i = 1;  
		for (Profil profil : profile) {
			if (profil != null) {
				profileText += (i++) + ". " + profil.toString() + "\n";
			}
		} //for
		return profileText.equals("") ? null : profileText;
	}
	
	
	/** Speichert die Profile in einer Datei. 
	 * @return true, falls Speicherung erfolgreich, false sonst
	 */
	public boolean profileSpeichern() throws IOException {
		String filePfad = pathFestelegen();

		try {
			File file = new File(filePfad);
			FileOutputStream fos = new FileOutputStream(file);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			for (int i = 0; i < profile.length; i++){
				oos.writeObject(profile[i]);
			}
			gibDateiInfos(file);
			return true;
		} catch (Exception e){
			e.printStackTrace();
			return false;
		}
	}

	public String pathFestelegen() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("(1) Eigenen Pfad festlegen");
		System.out.println("(2) Keinen eigenen Pfad festlegen");
		int chooseNumber = Integer.parseInt(br.readLine());
		String returnString = "";
		switch (chooseNumber){
			case 1:
				System.out.println("Bitte eigenen Pfad eingeben: ");
				String filePath = br.readLine();
				File file = new File(filePath);
				if(file.exists()){
					returnString = filePath;
				} else {
					returnString = filePath;
				}
				break;
			case 2:
				returnString = "src/Profile.txt";
				break;
			default:
				break;
		}
		return returnString;
	}

	public String pathAbfragen() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("(1) Profile aus benutzerdefinierten Pfad laden?");
		System.out.println("(2) Profile aus src/Profile.txt laden?");
		int chooseNumber = Integer.parseInt(br.readLine());
		String returnString = "";
		switch (chooseNumber){
			case 1:
				System.out.println("Bitte eigenen Pfad eingeben: ");
				String filePath = br.readLine();
				File file = new File(filePath);
				if(file.exists()){
					returnString = filePath;
				} else {
					returnString = filePath;
				}
				break;
			case 2:
				returnString = "src/Profile.txt";
				break;
			default:
				break;
		}
		return returnString;
	}

	
	/** Laedt Profile aus einer Datei. 
	 * @return true, falls Laden erfolgreich, false sonst
	 */
	public boolean profileLaden() throws IOException {
		String filePath = pathAbfragen();

		try{
			File file = new File(filePath);
			FileInputStream fis = new FileInputStream(file);
			ObjectInputStream ois = new ObjectInputStream(fis);
			for (int i = 0; i < profile.length; i++){
				profile[i] = (Profil) ois.readObject();
			}
			return true;
		} catch (Exception e){

			return false;
		}
	}

	

	/** Loescht alle Profile aus dem Datencontainer.
	 * Wird vor dem Laden aus einer Datei benoetigt, um Altdaten aus dem Container zu entfernen.
	 */
	public void alleProfileLoeschen() {
		for (int i = 0; i < profile.length; i++) {
			profile[i] = null;
		}
	}
	
	
	/** Gibt Informationen zur Datei der Objektserialisierung (sofern vorhanden) als String zur�ck.
	 * @return Die Dateiinfos als String
	 */
	public String gibDateiInfos(File datei) {

    	String dateiInfos = "";
        if (datei != null && datei.exists()) {
	        dateiInfos += "\nInformationen zu " + datei.getName() + ":\n\n";
			System.out.println("Absoluter Pfad: " + datei.getAbsolutePath());
			System.out.println("Letzte Änderung: " + new Date(datei.lastModified()));
			System.out.println("Größe in Bytes: " + datei.length());
        } else {
        	dateiInfos += "Datei nicht gefunden.\n";
        }
        return dateiInfos;
	}

		
	/** Hilfsmethode zum Schliessen von Streams, die von den Speichern/Laden-Methoden aufgerufen wird.
	 *  Das Schliessen kann in Ausnahmefaellen eine IOException ausloesen, die aber so unwahrscheinlich ist
	 *  (Platte voll, ...), dass sie nicht behandelt wird.
	 * @param closeable der zu schliessende Stream
	 */
	private void closeQuietly(Closeable closeable) {
	    if (closeable != null) {
	        try {
	            closeable.close();
	        } catch (IOException ex) {
	            // ignore
	        }
	    }
	}



}