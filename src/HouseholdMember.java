import java.sql.Date;
public class HouseholdMember {
	
	private String memberID;
	private int householdID;
	private String citizenID;
	private String relationship;
	private Date joinDate;
	private Date leaveDate;
	
	
	public HouseholdMember() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public HouseholdMember(String memberID, int householdID, String citizenID, String relationship, Date joinDate,
			Date leaveDate) {
		super();
		this.memberID = memberID;
		this.householdID = householdID;
		this.citizenID = citizenID;
		this.relationship = relationship;
		this.joinDate = joinDate;
		this.leaveDate = leaveDate;
	}
	
	
	public String getMemberID() {
		return memberID;
	}
	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
	public int getHouseholdID() {
		return householdID;
	}
	public void setHouseholdID(int householdID) {
		this.householdID = householdID;
	}
	public String getCitizenID() {
		return citizenID;
	}
	public void setCitizenID(String citizenID) {
		this.citizenID = citizenID;
	}
	public String getRelationship() {
		return relationship;
	}
	public void setRelationship(String relationship) {
		this.relationship = relationship;
	}
	public Date getJoinDate() {
		return joinDate;
	}
	public void setJoinDate(Date joinDate) {
		this.joinDate = joinDate;
	}
	public Date getLeaveDate() {
		return leaveDate;
	}
	public void setLeaveDate(Date leaveDate) {
		this.leaveDate = leaveDate;
	}
	
	
	@Override
	public String toString() {
		return "HouseholdMember [memberID=" + memberID + ", householdID=" + householdID + ", citizenID=" + citizenID
				+ ", relationship=" + relationship + ", joinDate=" + joinDate + ", leaveDate=" + leaveDate + "]";
	}
	
	
	
	

}
