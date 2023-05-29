package gdp2.pv.service;

import gdp2.pv.model.*;
import gdp2.pv.view.*;

import java.io.*;
import java.time.*;
import java.util.*;
import java.util.stream.*;


/** Service-Klasse Partnervermittlung zur Verwaltung und zum Matching von Profilen
 */ 
public class PartnervermittlungCopy implements filterInterface{

	PartnervermittlungUI pvUI = new PartnervermittlungUI();
	
	private static final int MAX_PROFILE = 100;
	private LinkedList<Profil> profile = new LinkedList<>();
	public List<Profil> maleList;
	public List<Profil> femaleList;
	public List<Profil> transList;
	public List<Profil> singleList;
	public List<Profil> takenList;
	public List<Profil> smokerList;
	public List<Profil> noSkomerList;
	public List<Profil> AlterGruppe1List; //18-22
	public List<Profil> AlterGruppe2List; //23-30
	public List<Profil> AlterGruppe3List; //31-40
	public List<Profil> AlterGruppe4List; //41-50
	public List<Profil> AlterGruppe5List; //50+



	/** Die fillArray Methode ersetzt die profilEintragen Methoden und dient dazu
	 * das Array profile mit den erstellten Profilen zu füllen
	 */


	public void fillArray(Profil profil) {
		if (profile.size() < MAX_PROFILE) {
			profile.add(profil);
		} else {
			System.out.println("Kein Platz mehr für neue Profile");
		}
	}


	/** Die filterMethode erstellt erst eine Liste, in der alle Profile aus dem profile-Array rein geschrieben werden
	 * und dann werden alle Profile gefiltern und ihre gefilterten Listen eingetragen.
	 */
	public void filterNachWahl(int filterWahl, int erweiterteFilterWahl){
		List<Profil> profileListe = new ArrayList<>();
		for (Profil p : profile){
			if (p == null){
				break;
			} else {
				profileListe.add(p);
			}
		}
		switch (filterWahl){
			case 1:
				switch (erweiterteFilterWahl){
					case 1:
						maleList = profileListe.stream().filter(p -> p.getGender().equals("male")).collect(Collectors.toList());
						break;
					case 2:
						femaleList = profileListe.stream().filter(p -> p.getGender().equals("female")).collect(Collectors.toList());
						break;
					case 3:
						transList = profileListe.stream().filter(p -> p.getGender().equals("trans")).collect(Collectors.toList());
						break;
				}
				break;
			case 2 :
				switch (erweiterteFilterWahl){
					case 1:
						singleList = profileListe.stream().filter(p -> p.getRelationshipStatus().equals("single")).collect(Collectors.toList());
						break;
					case 2:
						takenList = profileListe.stream().filter(p -> p.getRelationshipStatus().equals("taken")).collect(Collectors.toList());
						break;
				}
				break;
			case 3:
				switch (erweiterteFilterWahl){
					case 1:
						smokerList = profileListe.stream().filter(p -> p.isSmoker()==true).collect(Collectors.toList());
						break;
					case 2:
						noSkomerList = profileListe.stream().filter(p -> p.isSmoker()==false).collect(Collectors.toList());
						break;
				}
				break;
			case 4:
				switch (erweiterteFilterWahl){
					case 1:
						AlterGruppe1List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==1).collect(Collectors.toList());
						break;
					case 2:
						AlterGruppe2List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==2).collect(Collectors.toList());
						break;
					case 3:
						AlterGruppe3List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==3).collect(Collectors.toList());
						break;
					case 4:
						AlterGruppe4List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==4).collect(Collectors.toList());
						break;
					case 5:
						AlterGruppe5List = profileListe.stream().filter(p -> alterBerechnen(p.getDateOfBrith())==5).collect(Collectors.toList());
						break;
				}
				break;
		}
	}

	/** Die filterListeAusgeben Methode gibt die Liste aus, die man in Menüpunkt 7 ausgewählt hat.
	 * @param whichList welche Liste ausgegeben werden soll.
	 */
	public String filterListeAusgeben(String whichList){
		if (whichList.equals("male")){
			for (Profil p : maleList){
				return p.toString();
			}
		} else if (whichList.equals("female")) {
			for (Profil p : femaleList){
				return p.toString();
			}
		} else if (whichList.equals("trans")) {
			for (Profil p : transList){
				return p.toString();
			}
		} else if (whichList.equals("single")) {
			for (Profil p : singleList){
				return p.toString();
			}
		} else if (whichList.equals("taken")) {
			for (Profil p : takenList){
				return p.toString();
			}
		} else if (whichList.equals("smoker")) {
			for (Profil p : smokerList){
				return p.toString();
			}
		} else if (whichList.equals("noSmoker")) {
			for (Profil p : noSkomerList){
				return p.toString();
			}
		} else if (whichList.equals("AG1")) {
			for (Profil p : AlterGruppe1List){
				return p.toString();
			}
		} else if (whichList.equals("AG2")) {
			for (Profil p : AlterGruppe2List){
				return p.toString();
			}
		} else if (whichList.equals("AG3")) {
			for (Profil p : AlterGruppe3List){
				return p.toString();
			}
		} else if (whichList.equals("AG4")) {
			for (Profil p : AlterGruppe4List){
				return p.toString();
			}
		} else if (whichList.equals("AG5")) {
			for (Profil p : AlterGruppe5List){
				return p.toString();
			}
		}
			return "Ungültige Eingabe";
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
		for (Profil profil : profile) {
			if (profil != null && profil.getUUID().compareTo(uuid) == 0) {
				profile.remove(profil);
				return true;
			}
		}
		return false;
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


	public boolean profileSpeichern(String pfad) throws IOException {
		String filePfad = pfad;

		try {
			File file = new File(filePfad);
			FileOutputStream fos = new FileOutputStream(file);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			for (Profil profil : profile) {
				oos.writeObject(profil);
			}
			pvUI.gibDateiInfos(file);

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
	public String pathFestelegen(int welcherPfad, String eigenerPfad) throws IOException {
		String returnString = "";
		switch (welcherPfad){
			case 1:
				File file = new File(eigenerPfad);
				if(file.exists()){
					returnString = eigenerPfad;
				} else {
					file.getParentFile().mkdir();
					returnString = eigenerPfad;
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
	public String pathAbfragen(int welcherPfad, String eigenerPfad) throws IOException {
		String returnString = "";
		switch (welcherPfad){
			case 1:
				File file = new File(eigenerPfad);
				if(file.exists()){
					returnString = eigenerPfad;
				} else {
					returnString = eigenerPfad;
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

	public boolean profileLaden(String pfad) throws IOException {
		String filePath = pfad;

		try{
			File file = new File(filePath);
			FileInputStream fis = new FileInputStream(file);
			ObjectInputStream ois = new ObjectInputStream(fis);
			profile.clear();
			while (true) {
				try {
					Profil profil = (Profil) ois.readObject();
					profile.add(profil);
				} catch (EOFException e) {
					break;
				}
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
		profile.clear();
	}
	
	
	/** Gibt Informationen zur Datei der Objektserialisierung (sofern vorhanden) als String zur�ck.
	 * @return Die Dateiinfos als String
	 */





		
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