package gdp2.pv.service;

import gdp2.pv.model.Profil;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.UUID;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;


/** Service-Klasse Partnervermittlung zur Verwaltung und zum Matching von Profilen
 */ 
public class Partnervermittlung {
private static final String DATEINAME_OBJ = "Profile.obj"; 
	private static final String DATEINAME_TEXT = "profile.txt"; 
	
	
	private static final int MAX_PROFILE = 100;

	private Profil[] profile = new Profil[MAX_PROFILE];	//Array zum Speichern der Profile

	private int zaehler = 0;							//zaehler, um neue Profile an der richtigen Stelle abzulegen

	
	/** Nimmt ein Profil entgegen und traegt es in den Profil-Container ein.
      * @param profil Das zu speichernde Profil.
	 */ 
	public void profilEintragen(Profil profil) {
			
		if (zaehler >= profile.length - 1) 	//noch Platz vorhanden?
			return;							//wenn nein, Methode verlassen

			//Profil eintragen und danach zaehler inkrementieren
			profile[zaehler++] = profil;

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
//	public boolean profileSpeichern1() {
//		BufferedWriter bw = null;
//		boolean ok ;
//		try {
//			bw = new BufferedWriter(new FileWriter(DATEINAME_TEXT));
//			
//			for(Profil pro: profile) {
//				if (pro != null) {
//					bw.write(String.valueOf(pro.getAge()));
//					bw.newLine();
//					bw.write(pro.getGender());
//					bw.newLine();
//					bw.write(pro.getInterests());
//					bw.newLine();
//					bw.write(pro.getLocation());
//					bw.newLine();
//					bw.write(pro.getRelationshipStatus());
//					bw.newLine();
//					bw.write(pro.getOccupation());
//					bw.newLine();
//					bw.write(String.valueOf(pro.isSmoker()));
//					bw.newLine();
//					bw.write(pro.getEducationLevel());
//					bw.newLine();
//					bw.write(pro.getAboutMe());
//					bw.newLine();
//		
//				}
//			}//for
//			ok = true;
//		}
//			catch (IOException e) {
//	            System.out.println("Fehler beim Speichern der Profile: " + e.getMessage());
//	            ok = false;
//	        }
//			 finally {
//				 closeQuietly(bw); //Ausgabestorm schleißen
//			 }
//	
//			return ok;	//Speicherung erfolgreich
//		}
//			
			
			
		
//	}
	public boolean profileSpeichern() {
		ObjectOutputStream oos= null;
		boolean ok;
		
		try {
			 oos = new ObjectOutputStream(new FileOutputStream(DATEINAME_OBJ)); //die Profilobjekte in die Datei zu schreiben
			 
			 for(Profil pro : profile) {
				 if(pro != null) {
					 //Profilobjekt als ganzes in den Stream schreiben
					 oos.writeObject(pro);
				 } 
			 }//for
			 oos.flush(); //Buffer in die Ausgabe leeren
			 ok = true; //Speicherung erfolgreich
		}
		catch (IOException e) {
            System.out.println("Fehler beim Speichern der Profile: " + e.getMessage());
            ok = false;
        }
		 finally {
			 closeQuietly(oos); //Ausgabestorm schleißen
		 }

		return ok;	//Speicherung erfolgreich
	}
	
	/** Laedt Profile aus einer Datei. 
	 * @return true, falls Laden erfolgreich, false sonst
	 */
//	public boolean profileLaden1() {
//		Profil pro;
//		BufferedReader br = null;
//		boolean ok;
//		
//		try {
//			br = new BufferedReader(new FileReader(DATEINAME_TEXT));
//			zaehler = 0;   // Arrayindex zuruecksetzen
//		
//			while(br.ready()) {
//				pro = new Profil();
//			    pro.setAge(Integer.parseInt(br.readLine()));
//			    pro.setGender(br.readLine());
//			    pro.setInterests(br.readLine());
//			    pro.setLocation(br.readLine());
//			    pro.setRelationshipStatus(br.readLine());
//			    pro.setOccupation(br.readLine());
//			    pro.setSmoker(Boolean.parseBoolean( br.readLine()));
//			    pro.setEducationLevel(br.readLine());
//			    pro.setAboutMe(br.readLine());
//			    
//			    profile[zaehler++] = pro;
//			}//while
//			    ok = true;
//			}
//		catch ( IOException e) {
//          System.out.println("Fehler beim Laden der Profile: " + e.getMessage());
//          ok = false;
//          
//      }
//		finally {
//			 closeQuietly(br); //Eingabe schleißen
//		 }
//		return ok;
//	}
	public boolean profileLaden() {
		Object obj;
		ObjectInputStream ois = null;
		boolean ok;
		
		try {
			ois = new ObjectInputStream(new FileInputStream(DATEINAME_OBJ));
			zaehler = 0;    // Arrayindex zuruecksetzen
			
			while((obj = ois.readObject()) != null) {
				if (obj instanceof Profil) {
					profile[zaehler++] = (Profil) obj;   //profil in array einfügen
				}
				}//while
			ok = true;    // laden erfolgreich
//            profiles = (Profile[]) ois.readObject();
//            System.out.println("Profile wurden erfolgreich geladen.");
        } 
		catch (EOFException e) {
			ok= true;
		}
		catch (IOException | ClassNotFoundException e) {
            System.out.println("Fehler beim Laden der Profile: " + e.getMessage());
            ok = false;
            
        }
		finally {
			 closeQuietly(ois); //Eingabestorm schleißen
		 }

		return ok;	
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
       datei = new File(DATEINAME_TEXT);
    	String dateiInfos = "";
        if (datei != null && datei.exists()) {
	        dateiInfos += "\nInformationen zu " + datei.getName() + ":\n\n";
	        dateiInfos += "AbsolutePath " + datei.getAbsolutePath() + "n\n";
	        dateiInfos += "lastModified " + datei.lastModified() + "\n";
	        dateiInfos += "length " + datei.length() + " bytes\n";

	        // ## to do ##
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
