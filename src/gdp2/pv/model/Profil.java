package gdp2.pv.model;

import java.io.*;
import java.time.*;
import java.util.*;

public class Profil implements Serializable {

	/** Erst wurden alle Eigenschaften deklariert und dann zu jeder eine Getter- und Setter-Methode erstellt.
	 * Am Ende gibt die toString-Methode alle Eigenschaften als String zurück.
	 */
	private UUID uuid;
	private String name;
	private LocalDate dateOfBirth;
	private String gender;
	private String[] interests;
	private String location;
	private String photo;
	private String relationshipStatus;
	private String occupation;
	private boolean smoker;
	private String educationLevel;
	private String aboutMe;

	public UUID getUUID() {
		return uuid;
	}

	public void setUUID(UUID uuid) {
		this.uuid = uuid;
	}

	public String getName(){
		return name;
	}

	public void setName(String name){
		this.name = name;
	}


	public LocalDate getDateOfBrith() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String[] getInterests() {
		return interests;
	}

	public void setInterests(String[] interests) {
		this.interests = interests;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getRelationshipStatus() {
		return relationshipStatus;
	}

	public void setRelationshipStatus(String relationshipStatus) {
		this.relationshipStatus = relationshipStatus;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public boolean isSmoker() {
		return smoker;
	}

	public void setSmoker(boolean smoker) {
		this.smoker = smoker;
	}

	public String getEducationLevel() {
		return educationLevel;
	}

	public void setEducationLevel(String educationLevel) {
		this.educationLevel = educationLevel;
	}

	public String getAboutMe() {
		return aboutMe;
	}

	public void setAboutMe(String aboutMe) {
		this.aboutMe = aboutMe;
	}

	@Override
	public  String toString() {
		return "Profil [uuid= " + uuid + ", name= " + name + ", dateOfBirth= " + dateOfBirth + ", gender= " + gender + ", interests= " + Arrays.toString(interests)
				+ ", location= " + location + ", photo= " + photo + ", relationshipStatus= " + relationshipStatus
				+ ", occupation= " + occupation + ", smoker= " + smoker + ", educationLevel= " + educationLevel
				+ ", aboutMe= " + aboutMe + "]";
	}

}//public class Profil
