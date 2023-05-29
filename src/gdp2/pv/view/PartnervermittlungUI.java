package gdp2.pv.view;

import gdp2.pv.model.*;
import gdp2.pv.service.*;

import java.io.*;
import java.text.*;
import java.time.*;
import java.time.format.*;
import java.util.*;


/** Konsolen-UI fuer PartnervermittlungCopy
*/
public class PartnervermittlungUI {
		
	/** Liest Profildaten von der Standardeingabe ein, speichert diese in einem 
	 * Profil-Objekt und gibt das Objekt zurueck.
	 * @return Das erfolgreich erfasste Profil, null im Fehlerfall.
	 */

	public static Profil profilErfassen() {
		
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
			/**Zu beginn wird ein neues Objekt der Klasse Profil erstellt, in dass dann die Daten die ein Profil ausmachen
			 *eingetragen werden.
			 * Die UUID wird random erstellt und die anderen Daten werden mit Hilfe von br eingelesen.
			 * Am Ende wird dass Objekt Profil zurückgegeben
			 */
			Profil profil = new Profil();

			UUID uuid = UUID.randomUUID();
			profil.setUUID(uuid);

			System.out.println("Name: ");
			String name = br.readLine();
			profil.setName(name);


			boolean isValidInput = false;
			System.out.println("Geburtsdatum (dd.mm.yyyy): ");
			while(!isValidInput){
				String input = br.readLine();
				try {
					LocalDate unformDateOfBirth = LocalDate.parse(input, formatter);
					profil.setDateOfBirth(unformDateOfBirth);
					isValidInput = true;
				} catch (DateTimeParseException e){
					System.out.println("Ungültige Eingabe. Bitte gebe deine Eingabe erneut ein");
				}
			}

			boolean isValidGender = false;
			System.out.println("Geschlecht (male/female/trans): ");
			while (!isValidGender){
				String gender = br.readLine();
				if (gender.equals("male")){
					profil.setGender(gender);
					isValidGender = true;
				} else if (gender.equals("female")) {
					profil.setGender(gender);
					isValidGender = true;
				} else if (gender.equals("trans")) {
					profil.setGender(gender);
					isValidGender = true;
				} else {
					System.out.println("Ungültige Eingabe. Bitte gebe deine Eingabe erneut ein.");
				}
			}



			System.out.println("Interessen (maximal 10) falls keine Interessen mehr \"weiter\" eingeben: ");
			String[] interests = new String[10];
			for (int i = 0; i < interests.length; i++){
				String interest = br.readLine();
				if (interest.equals("weiter")){
					break;
				}
				interests[i] = interest;
			}
			profil.setInterests(interests);

			System.out.println("Wohnort: ");
			String location = br.readLine();
			profil.setLocation(location);


			boolean isValidRelationshipStatus = false;
			System.out.println("Beziehungsstatus (single/taken): ");
			while (!isValidRelationshipStatus){
				String relationshipStatus = br.readLine();
				if (relationshipStatus.equals("taken")){
					profil.setRelationshipStatus(relationshipStatus);
					isValidRelationshipStatus = true;
				} else if (relationshipStatus.equals("single")) {
					profil.setRelationshipStatus(relationshipStatus);
					isValidRelationshipStatus = true;
				} else {
					System.out.println("Ungültige Eingabe. Bitte gebe deine Eingabe erneut ein.");
				}
			}



			System.out.println("Beruf: ");
			String occupation = br.readLine();
			profil.setOccupation(occupation);


			boolean isValidSmoker = false;
			System.out.println("Raucher (true/false): ");
			while (!isValidSmoker){
				String smokerYesNo = br.readLine();
				boolean smoker = Boolean.parseBoolean(smokerYesNo);
				if (smokerYesNo.equals("true")){
					profil.setSmoker(smoker);
					isValidSmoker = true;
				} else if (smokerYesNo.equals("false")) {
					profil.setSmoker(smoker);
					isValidSmoker = true;
				} else {
					System.out.println("Ungültige Eingabe. Bitte gebe deine Eingabe erneut ein.");
				}
			}



			System.out.println("Bildungsstand: ");
			String educationLevel = br.readLine();
			profil.setEducationLevel(educationLevel);

			System.out.println("Ueber mich: ");
			String aboutMe = br.readLine();
			profil.setAboutMe(aboutMe);


			return profil;
		}

		catch (IOException e) {
			System.err.println("Fehler bei der Dateneingabe: " + e.getMessage());
			return null;
		}

		catch (NumberFormatException e) {
			System.err.println("Fehler bei der Zahleneingabe: " + e.getMessage());
			return null;
		}
	}

	public void gibDateiInfos(File datei) {
		if (datei != null && datei.exists()) {
			System.out.println("\nInformationen zu: " + datei.getName());
			System.out.println("Absoluter Pfad: " + datei.getAbsolutePath());
			System.out.println("Letzte Änderung: " + new Date(datei.lastModified()));
			System.out.println("Größe in Bytes: " + datei.length());
		} else {
			System.out.println("Datei nicht gefunden!");
		}
	}



	
	/** Zeigt das Hauptmenue und Untermenues an, gibt Eingaben an die Service-Klasse PartnervermittlungCopy
	 * weiter, nimmt deren Ausgaben entgegen und zeigt sie an.
	 * @param pv PartnervermittlungCopy-Objekt, mit dem kommuniziert wird.
	 */
	public static void zeigeMenue(PartnervermittlungCopy pv) {
		boolean ok;				//Rueckgabewert von Lese-/Schreiboperationen
		boolean ende = false;	//Abbruchbedingung fuer die Menueschleife
		int ziffer;				//fuer Menueauswahl
		Profil profil;			//fuer die Zwischenspeicherug von erfassten Profilen
		String uuidString;
		UUID uuid;

		if (pv == null) return;	//ohne Service-Objekt geht nichts
		
		//BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		//alternativ mit java.util.Scanner:			
		Scanner sc = new Scanner(System.in);

		//solange nicht Programmende gewaehlt, nach jeder Aktion wieder Menue anzeigen
		while (!ende) {
			System.out.println("\n(1) Profil erfassen");
			System.out.println("(2) Profil suchen");
			System.out.println("(3) Profil loeschen");
			System.out.println("(4) Profile ausgeben");
			System.out.println("(5) Profile speichern");
			System.out.println("(6) Profile laden");
			System.out.println("(7) Profile gefiltert suchen");
			System.out.println("(8) Programm beenden");

			try {
				//BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
				//ziffer = Integer.parseInt(br.readLine());	//Menueauswahl einlesen

				ziffer = Integer.parseInt(sc.nextLine());	//Menueauswahl einlesen

				switch (ziffer) {					
					case 1: //Profil erfassen
							profil = profilErfassen();
							if (profil != null) {
								pv.fillArray(profil);
								System.out.println("Erfassung erfolgreich.");
							}
							break;
							
					case 2: //Profil anhand seiner UUID suchen
							ok = false;
							do {
								System.out.println("Profil-UUID (nur Return -> zurueck): ");
								//uuidString = br.readLine();
								uuidString = sc.nextLine();
								if (uuidString.equals("")) break;	//zurueck zum Menue
								try {
									uuid = UUID.fromString(uuidString);
									ok = true;

									profil = pv.profilSuchen(uuid);
									if (profil != null) {
										System.out.println(profil.toString());
									} else {
										System.out.println("Nicht gefunden.");
									}
								} catch (IllegalArgumentException e) {
									System.err.println("Fehler: " + e.getMessage()); 
								}
							} while (!ok);
							
							break;
							
					case 3: //Profil anhand seiner UUID loeschen
							ok = false;
							do {
								System.out.println("Profil-UUID (nur Return -> zurueck): ");
								//uuidString = br.readLine();
								uuidString = sc.nextLine();
								if (uuidString.equals("")) break;	//zurueck zum Menue
								try {
									uuid = UUID.fromString(uuidString);

									ok = pv.profilLoeschen(uuid);
									if (ok) {
										System.out.println("Erfolgreich geloescht.");
									} else {
										System.out.println("Loeschen fehlgeschlagen.");
									}
								} catch (IllegalArgumentException e) {
									System.err.println("Fehler: " + e.getMessage()); 
								}
							} while (!ok);

							break;
						
					case 4: //Liste aller Profile ausgeben
							String profileAlsString = pv.gibProfileAlsString();
							if (profileAlsString != null) {
								System.out.println(profileAlsString);
							} else {
								System.out.println("Keine Profile gefunden.");
							}
							break;
							
					case 5: //Profile speichern
						System.out.println("(1) Eigenen Pfad festlegen");
						System.out.println("(2) Keinen eigenen Pfad festlegen");
						Scanner scanner2 = new Scanner(System.in);
						BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
						boolean richtigerPfad = false;
						int welcherPfad = 0;
						String eigenerPfad = "";
						while (!richtigerPfad){
							try {
								welcherPfad = scanner2.nextInt();
								if (welcherPfad == 1){
									System.out.println("Bitte eigenen Pfad eingeben: ");
									eigenerPfad = br.readLine();
									ok = pv.profileSpeichern(pv.pathFestelegen(welcherPfad, eigenerPfad));
									if (ok) {
										System.out.println("Speicherung erfolgreich.");
									} else {
										System.out.println("Fehler beim Speichern.");
									}
									richtigerPfad = true;
								} else if (welcherPfad == 2) {
									ok = pv.profileSpeichern(pv.pathFestelegen(welcherPfad, eigenerPfad));
									if (ok) {
										System.out.println("Speicherung erfolgreich.");
									} else {
										System.out.println("Fehler beim Speichern.");
									}
									richtigerPfad = true;
								} else {
									System.out.println("Ungültige Eingabe, bitte erneut eingeben");
								}
							} catch (InputMismatchException e){
								System.out.println("Ungültige Eingabe, bitte erneut eingeben");
								scanner2.next();
							}

						}
						break;
							
					case 6: //Profile laden
						Scanner scanner3 = new Scanner(System.in);
						System.out.println("(1) Profile aus benutzerdefinierten Pfad laden?");
						System.out.println("(2) Profile aus Profile-Ordner/Profile.txt laden?");
						int chooseNumber = 0;
						boolean richtigerPfadLaden = false;
						String eigenerPfadLaden = "";
						BufferedReader br2 = new BufferedReader(new InputStreamReader(System.in));
						while (!richtigerPfadLaden)
							try {
								chooseNumber = scanner3.nextInt();
								if (chooseNumber == 1){
									pv.alleProfileLoeschen();		//zunaechst Altdaten entfernen
									System.out.println("Bitte eigenen Pfad eingeben: ");
									eigenerPfadLaden = br2.readLine();

									ok = pv.profileLaden(pv.pathAbfragen(chooseNumber, eigenerPfadLaden));
									if (ok) {
										System.out.println("Laden erfolgreich.");
									} else {
										System.out.println("Fehler beim Laden.");
									}
									richtigerPfadLaden = true;
								} else if (chooseNumber == 2) {
									pv.alleProfileLoeschen();		//zunaechst Altdaten entfernen
									ok = pv.profileLaden(pv.pathAbfragen(chooseNumber, eigenerPfadLaden));
									if (ok) {
										System.out.println("Laden erfolgreich.");
									} else {
										System.out.println("Fehler beim Laden.");
									}
									richtigerPfadLaden = true;
								} else {
									System.out.println("Ungültige Eingabe, bitte erneut eingeben");
								}
							} catch (InputMismatchException e){
								System.out.println("Ungültige Eingabe, bitte erneut eingeben");
								scanner3.next();
							}
							break;

					case 7: //Profile gefiltert suchen
							Scanner scanner = new Scanner(System.in);
							PartnervermittlungUI pvUI = new PartnervermittlungUI();
							System.out.println("(1) Nach Geschlecht filtern");
							System.out.println("(2) Nach Beziehungsstatus filtern");
							System.out.println("(3) Nach Raucher filtern");
							System.out.println("(4) Nach Alter filtern");

							boolean filternNach = false;
							int filterWahl = 0;
						while (!filternNach) {
							try {
								filterWahl = scanner.nextInt();
								if (filterWahl == 1) {
									filternNach = true;
								} else if (filterWahl == 2) {
									filternNach = true;
								} else if (filterWahl == 3) {
									filternNach = true;
								} else if (filterWahl == 4) {
									filternNach = true;
								} else {
									System.out.println("Ungültige Eingabe, bitte erneut eingeben!");
								}
							} catch (InputMismatchException e) {
								System.out.println("Ungültige Eingabe, bitte erneut eingeben!");
								scanner.next();
							}
						}

							int erweiterteFilterWahl;

							switch (filterWahl){
								//case 1 Gender
								case 1:
									System.out.println("Bitte gebe ein Geschlecht ein (male, female, trans):");
									Scanner scanner4 = new Scanner(System.in);
									boolean rightGender = false;
									String gender = "";
									while (!rightGender){
										try {
											gender = scanner4.nextLine();
											if (gender.equals("male")){
												pv.filterNachWahl(1, 1);
												System.out.println(pv.filterListeAusgeben(gender));
												rightGender = true;
											} else if (gender.equals("female")) {
												pv.filterNachWahl(1, 2);
												System.out.println(pv.filterListeAusgeben(gender));
												rightGender = true;
											} else if (gender.equals("trans")) {
												pv.filterNachWahl(1, 3);
												System.out.println(pv.filterListeAusgeben(gender));
												rightGender = true;
											} else {
												System.out.println("Ungültige Eingabe, bitte erneut eingeben!");
											}
										} catch (InputMismatchException e){
											System.out.println("Ungültige Eingabe, bitte erneut eingeben!");
											scanner4.next();
										}
									}
									break;

								//case 2 Beziehungstatus
								case 2:
									System.out.println("(1) Nach single filtern");
									System.out.println("(2) Nach vergeben filtern");
									erweiterteFilterWahl = scanner.nextInt();

									switch (erweiterteFilterWahl) {
										case 1:
											pv.filterNachWahl(2, 1);
											System.out.println(pv.filterListeAusgeben("single"));
											break;
										case 2:
											pv.filterNachWahl(2, 2);
											System.out.println(pv.filterListeAusgeben("taken"));
											break;
									}
									break;

								//case 3 Raucher
								case 3:
									System.out.println("(1) Nach Raucher filtern");
									System.out.println("(2) Nach Nicht-Raucher filtern");
									erweiterteFilterWahl = scanner.nextInt();
									switch (erweiterteFilterWahl){
										case 1:
											pv.filterNachWahl(3, 1);
											System.out.println(pv.filterListeAusgeben("smoker"));
											break;
										case 2:
											pv.filterNachWahl(3, 2);
											System.out.println(pv.filterListeAusgeben("noSmoker"));
											break;
									}
									break;
								case 4:
									System.out.println("(1) Altergruppe1: 18-22 Jahre");
									System.out.println("(2) Altergruppe1: 23-30 Jahre");
									System.out.println("(3) Altergruppe1: 31-40 Jahre");
									System.out.println("(4) Altergruppe1: 41-50 Jahre");
									System.out.println("(5) Altergruppe1: 50+ Jahre");
									erweiterteFilterWahl = scanner.nextInt();
									switch (erweiterteFilterWahl){
										case 1:
											pv.filterNachWahl(4, 1);
											System.out.println(pv.filterListeAusgeben("AG1"));
											break;
										case 2:
											pv.filterNachWahl(4, 2);
											System.out.println(pv.filterListeAusgeben("AG2"));
											break;
										case 3:
											pv.filterNachWahl(4, 3);
											System.out.println(pv.filterListeAusgeben("AG3"));
											break;
										case 4:
											pv.filterNachWahl(4, 4);
											System.out.println(pv.filterListeAusgeben("AG4"));
											break;
										case 5:
											pv.filterNachWahl(4, 5);
											System.out.println(pv.filterListeAusgeben("AG5"));
											break;
									}
									break;
							}
							break;

					case 8: System.out.println("Programm wird beendet.");
							ende = true; 
							break;
							
					default: System.out.println("Keine gueltige Eingabe.");
				} //switch
			} catch (NumberFormatException | IOException e) {
				System.err.println("Keine gueltige Eingabe.");
			}
		} //while
		//br.close();
		sc.close();
	}

	/** main-Routine zur Menueanzeige fuer die PartnervermittlungCopy.
	  * @param args Kommandozeilenparameter, derzeit nicht verwendet
	 */ 
	public static void main(String[] args) throws IOException {
		//Service-Objekt erzeugen
		PartnervermittlungCopy pv = new PartnervermittlungCopy();
		//pv.profileLaden();
		
		//Menue zur User-Interaktion mit der PartnervermittlungCopy anzeigen
		zeigeMenue(pv);
	}
}