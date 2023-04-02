package gdp2.pv.model;

import java.util.UUID;

public class Profil {

	private UUID uuid;
	private int age;
	private String gender;
	private String interests;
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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getInterests() {
		return interests;
	}

	public void setInterests(String interests) {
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
	public String toString() {
		return "Profil [uuid=" + uuid + ", age=" + age + ", gender=" + gender + ", interests=" + interests
				+ ", location=" + location + ", photo=" + photo + ", relationshipStatus=" + relationshipStatus
				+ ", occupation=" + occupation + ", smoker=" + smoker + ", educationLevel=" + educationLevel
				+ ", aboutMe=" + aboutMe + "]";
	}

}//public class Profil
