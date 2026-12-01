import java.sql.Date;
public class Citizen {
	private String citizenID;
	private String fullName;
	private Date dateOfBirth;
	private boolean gender;
	private String hometown;
	private String occupation;
	private String phoneNumber;
	
	// Constructor
	public Citizen() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Citizen(String citizenID, String fullName, Date dateOfBirth, boolean gender, String hometown,
			String occupation, String phoneNumber) {
		super();
		this.citizenID = citizenID;
		this.fullName = fullName;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.hometown = hometown;
		this.occupation = occupation;
		this.phoneNumber = phoneNumber;
	}


	public String getCitizenID() {
		return citizenID;
	}


	public void setCitizenID(String citizenID) {
		this.citizenID = citizenID;
	}


	public String getFullName() {
		return fullName;
	}


	public void setFullName(String fullName) {
		this.fullName = fullName;
	}


	public Date getDateOfBirth() {
		return dateOfBirth;
	}


	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}


	public boolean isGender() {
		return gender;
	}


	public void setGender(boolean gender) {
		this.gender = gender;
	}


	public String getHometown() {
		return hometown;
	}


	public void setHometown(String hometown) {
		this.hometown = hometown;
	}


	public String getOccupation() {
		return occupation;
	}


	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}


	public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	@Override
	public String toString() {
		return "Citizen [citizenID=" + citizenID + ", fullName=" + fullName + ", dateOfBirth=" + dateOfBirth
				+ ", gender=" + gender + ", hometown=" + hometown + ", occupation=" + occupation + ", phoneNumber="
				+ phoneNumber + "]";
	}
	
	
	
	
	
	

}
