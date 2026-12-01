import java.sql.Date;
public class ResidenceHistory {
	
	private String historyID;
	private String citizenID;
	private String changeType;
	private String oldAddress;
	private String newAddress;
	private Date changeDate;
	private String note;
	
	public ResidenceHistory() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ResidenceHistory(String historyID, String citizenID, String changeType, String oldAddress, String newAddress,
			Date changeDate, String note) {
		super();
		this.historyID = historyID;
		this.citizenID = citizenID;
		this.changeType = changeType;
		this.oldAddress = oldAddress;
		this.newAddress = newAddress;
		this.changeDate = changeDate;
		this.note = note;
	}

	public String getHistoryID() {
		return historyID;
	}

	public void setHistoryID(String historyID) {
		this.historyID = historyID;
	}

	public String getCitizenID() {
		return citizenID;
	}

	public void setCitizenID(String citizenID) {
		this.citizenID = citizenID;
	}

	public String getChangeType() {
		return changeType;
	}

	public void setChangeType(String changeType) {
		this.changeType = changeType;
	}

	public String getOldAddress() {
		return oldAddress;
	}

	public void setOldAddress(String oldAddress) {
		this.oldAddress = oldAddress;
	}

	public String getNewAddress() {
		return newAddress;
	}

	public void setNewAddress(String newAddress) {
		this.newAddress = newAddress;
	}

	public Date getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(Date changeDate) {
		this.changeDate = changeDate;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	
	@Override
	public String toString() {
		return "ResidenceHistory [historyID=" + historyID + ", citizenID=" + citizenID + ", changeType=" + changeType
				+ ", oldAddress=" + oldAddress + ", newAddress=" + newAddress + ", changeDate=" + changeDate + ", note="
				+ note + "]";
	}
	
	
	
	

}
