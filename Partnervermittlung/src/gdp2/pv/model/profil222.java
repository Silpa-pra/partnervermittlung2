package gdp2.pv.model;

import java.util.UUID;
import java.util.Scanner;


public class Profil {

	private UUID uuid;
	private String name;
	private String gender;
	private String interest;
	private int age;
	
	public Profil (String vorname, String geschelcht, String hobby, int alt) {
       name = vorname;
       gender = geschelcht;
       interest = hobby;
       age = alt;
	}
	
	
	public UUID getUUID() {
		return uuid;
	}

	public void setUUID(UUID uuid) {
		this.uuid = uuid;
	}
	



		

//	public void person() {
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println( "Bitte geben Sie Ihr Name : ");
//		String name = sc.next();
//		
//		System.out.println("Bitte geben sie Ihre geschlecht ein :  ");
//		String gender = sc.next();
//		
//		System.out.println  ( "Bitte geben Sie Ihre Hobby ein : ");
//		String interest = sc.next();
//		
//		System.out.println( "Bitte geben Sie Ihr Alter ein : ");
//		int age = sc.nextInt();
//		
//		System.out.println("Name : " + name );
//		System.out.println("Gender : " + gender );
//		System.out.println("Hobby : " + interest );
//		System.out.println("Age : " + age );
//		
//
//	}
	@Override
	public String toString() {
		String ausgabe;
		
	ausgabe =  "Name des nutzer : " + name +"\n"+ "Gender : " + gender +
			"\n" +"Interest : " + interest + "\n" + "Age : " + age ;	//## dummy ##
		//age group, gender, interests, place of residence/region
	
	return ausgabe;
	}
	
	
	public static void main(String[] args) {
//	String	vorname, String geschelcht, String hobby, int age
		Profil xman = new Profil ("Spy", "xx", "cosplay", 25 );
		Profil jake = new Profil ("Jake", "Male", "Lego", 21);
		
		
		System.out.println(xman.toString());
	
		System.out.println(jake.toString());
	}
}
