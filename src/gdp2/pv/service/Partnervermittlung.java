package gdp2.pv.service;

import gdp2.pv.model.Profil;

import java.io.*;
import java.time.*;
import java.util.*;
import java.util.stream.*;


/** Service-Klasse Partnervermittlung zur Verwaltung und zum Matching von Profilen
 */ 
public class Partnervermittlung {
	
	private static final int MAX_PROFILE = 100;
	private Profil[] profile = new Profil[MAX_PROFILE];	//Array zum Speichern der Profile
	List<Profil> maleList;
	List<Profil> femaleList;
	List<Profil> transList;
	List<Profil> singleList;
	List<Profil> takenList;
	List<Profil> smokerList;
	List<Profil> noSkomerList;
	List<Profil> AlterGruppe1List; //18-22
	List<Profil> AlterGruppe2List; //23-30
	List<Profil> AlterGruppe3List; //31-40
	List<Profil> AlterGruppe4List; //41-50
	List<Profil> AlterGruppe5List; //50+





	/** Die fillArray Methode ersetzt die profilEintragen Methoden und dient dazu
	 * das Array profile mit den erstellten Profilen zu füllen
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


	/** Die filterMethode erstellt erst eine Liste, in der alle Profile aus dem profile-Array rein geschrieben werden
	 * und dann werden alle Profile gefiltern und ihre gefilterten Listen eingetragen.
	 */
	public void filterMethode(){
		List<Profil> profileListe = new ArrayList<>();
		for (Profil p : profile){
			if (p == null){
				break;
			} else {
				profileListe.add(p);
			}
		}
		maleList = profileListe.stream().filter(p -> p.getGender().equals("male")).collect(Collectors.toList());
		femaleList = profileListe.stream().filter(p -> p.getGender().equals("female")).collect(Collectors.toList());
		transList = profileListe.stream().filter(p -> p.getGender().equals("trans")).collect(Collectors.toList());
		singleList = profileListe.stream().filter(p -> p.getRelationshipStatus().equals("single")).collect(Collectors.toList());
		takenList = profileListe.stream().filter(p -> p.getRelationshipStatus().equals("taken")).collect(Collectors.toList());
		smokerList = profileListe.stream().filter(p -> p.isSmoker()==true).collect(Collectors.toList());
		noSkomerList = profileListe.stream().filter(p -> p.isSmoker()==false).collect(Collectors.toList());

		AlterGruppe1List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==1).collect(Collectors.toList());
		AlterGruppe2List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==2).collect(Collectors.toList());
		AlterGruppe3List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==3).collect(Collectors.toList());
		AlterGruppe4List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==4).collect(Collectors.toList());
		AlterGruppe5List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==5).collect(Collectors.toList());
	}

	/** Die filterListeAusgeben Methode gibt die Liste aus, die man in Menüpunkt 7 ausgewählt hat.
	 * @param whichList welche Liste ausgegeben werden soll.
	 */
	public void filterListeAusgeben(String whichList){
		if (whichList.equals("male")){
			for (Profil p : maleList){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("female")) {
			for (Profil p : femaleList){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("trans")) {
			for (Profil p : transList){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("single")) {
			for (Profil p : singleList){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("taken")) {
			for (Profil p : takenList){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("smoker")) {
			for (Profil p : smokerList){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("noSmoker")) {
			for (Profil p : noSkomerList){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("AG1")) {
			for (Profil p : AlterGruppe1List){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("AG2")) {
			for (Profil p : AlterGruppe2List){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("AG3")) {
			for (Profil p : AlterGruppe3List){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("AG4")) {
			for (Profil p : AlterGruppe4List){
				System.out.println(p.toString());
			}
		} else if (whichList.equals("AG5")) {
			for (Profil p : AlterGruppe5List){
				System.out.println(p.toString());
			}
		}
	}


	/** Diese Methode berechnet das Alter aus dem aktuellen Datum und dem angegebenen Geburtstag. Die Methode
	 * wurde ertellt, um die Profile nach dem Alter sortieren zu können.
	 * @param birthday ist das Geburtsdatum der Profile.
	 * @return die Altergruppe, nach denen die Profile sortiert werde.
	 */
	public int alterBerechnen(LocalDate birthday){
		int Altergruppe = 0;
		LocalDate currentDate = LocalDate.now();
		int age = Period.between(birthday, currentDate).getYears();
		if ((age>= 18) && (age<=22)){
			Altergruppe = 1;
		}
		if ((age>= 23) && (age<=30)){
			Altergruppe = 2;
		}
		if ((age>= 31) && (age<=40)){
			Altergruppe = 3;
		}
		if ((age>= 41) && (age<=50)){
			Altergruppe = 4;
		}
		if (age>50){
			Altergruppe = 5;
		}
		return Altergruppe;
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

	/** Wird zu Beginn der profileSpeichern Methode aufgerufen, um
	 * auf Wunsch einen eigenen Pfad zum Speichern anzugeben, ansonsten
	 * wird ein vorgegebenener Pfad verwendet
	 * */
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
				File folder = new File("Profile-Ordner");
				folder.mkdir();
				returnString = "Profile-Ordner/Profile.txt";
				break;
			default:
				break;
		}
		return returnString;
	}


	/** Wird zu Beginn der profileLaden Methode aufgerufen, um
	 * auf Wunsch einen eigenen Pfad zum Laden anzugeben, ansonsten
	 * wird ein vorgegebenener Pfad verwendet
	 * */
	public String pathAbfragen() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("(1) Profile aus benutzerdefinierten Pfad laden?");
		System.out.println("(2) Profile aus Profile-Ordner/Profile.txt laden?");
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
				returnString = "Profile-Ordner/Profile.txt";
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