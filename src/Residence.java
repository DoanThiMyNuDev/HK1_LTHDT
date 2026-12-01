import java.sql.Date;
public class Residence {
	
	private String residenceID;
	private String citizenID;
	private String residencetype;
	private String address;
	private Date startDate;
	private Date endDate;
	private String status;
	
	
	public Residence() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Residence(String residenceID, String citizenID, String residencetype, String address, Date startDate,
			Date endDate, String status) {
		super();
		this.residenceID = residenceID;
		this.citizenID = citizenID;
		this.residencetype = residencetype;
		this.address = address;
		this.startDate = startDate;
		this.endDate = endDate;
		this.status = status;
	}


	public String getResidenceID() {
		return residenceID;
	}


	public void setResidenceID(String residenceID) {
		this.residenceID = residenceID;
	}


	public String getCitizenID() {
		return citizenID;
	}


	public void setCitizenID(String citizenID) {
		this.citizenID = citizenID;
	}


	public String getResidencetype() {
		return residencetype;
	}


	public void setResidencetype(String residencetype) {
		this.residencetype = residencetype;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public Date getStartDate() {
		return startDate;
	}


	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}


	public Date getEndDate() {
		return endDate;
	}


	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "Residence [residenceID=" + residenceID + ", citizenID=" + citizenID + ", residencetype=" + residencetype
				+ ", address=" + address + ", startDate=" + startDate + ", endDate=" + endDate + ", status=" + status
				+ "]";
	}
	
	
	
	
}
