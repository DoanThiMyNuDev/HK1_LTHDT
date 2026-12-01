import java.sql.Date;
public class Household {
	
	private int householdID;
	private String address;
	private Date createdDate;
	
	
	public Household() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public Household(int householdID, String address, Date createdDate) {
		super();
		this.householdID = householdID;
		this.address = address;
		this.createdDate = createdDate;
	}
	
	
	public int getHouseholdID() {
		return householdID;
	}
	public void setHouseholdID(int householdID) {
		this.householdID = householdID;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	@Override
	public String toString() {
		return "Household [householdID=" + householdID + ", address=" + address + ", createdDate=" + createdDate + "]";
	}
	
	
	
}
