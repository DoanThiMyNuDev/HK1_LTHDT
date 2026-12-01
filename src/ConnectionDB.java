import java.sql.*;
import java.util.ArrayList;
public class ConnectionDB {
		
		Connection con;
		Statement stmt;
		
		ArrayList<Citizen> listCitizen = new ArrayList<Citizen>();
	    ArrayList<Household> listHousehold = new ArrayList<Household>();
	    ArrayList<HouseholdMember> listMember = new ArrayList<HouseholdMember>();
	    ArrayList<Residence> listResidence = new ArrayList<Residence>();
	    ArrayList<ResidenceHistory> listHistory = new ArrayList<ResidenceHistory>();
	    
	    
	    public ConnectionDB() {
	    	try {
	    		
	    		this.con = DriverManager.getConnection("jdbc:sqlserver://localhost:1434;"
						+ "databaseName=WardDB;" 
						+ "encrypt=true;"
						+ "integratedSecurity=true;"
						+ "trustServerCertificate=true;");
	    		
	    		this.stmt = con.createStatement();
	    		
	    		//in dữ liệu các bảng ra
	    		
	    		String sql1 = "SELECT* FROM Citizen";
	    		ResultSet rs1 = stmt.executeQuery(sql1);
	    		while (rs1.next()) {
	    		
	    			String citizenID = rs1.getString(1);
	    			String fullName = rs1.getString(2);
	    			Date dateOfBirth = rs1.getDate(3);
	    			boolean gender = rs1.getBoolean(4);
	    			String hometown = rs1.getString(5);
	    			String occupation = rs1.getString(6);
	    			String phoneNumber = rs1.getString(7);
	    			
	    			Citizen c = new Citizen(citizenID, fullName, dateOfBirth, gender, hometown, occupation, phoneNumber);
	    			listCitizen.add(c);
	    			System.out.println(c);
	   
	    		}
	    		String sql2 = "SELECT* FROM Household";
	    		ResultSet rs2 = stmt.executeQuery(sql2);
	    		while (rs2.next()) {
	    			int householdID = rs2.getInt(1);
	                String address = rs2.getString(2);
	                Date createdDate = rs2.getDate(3);

	                Household h = new Household(householdID, address, createdDate);
	                listHousehold.add(h);
	                System.out.println(h);
	    		}
	    		
	    		String sql3 = "SELECT* FROM HouseholdMember";
	    		ResultSet rs3 = stmt.executeQuery(sql3);
	    		while (rs3.next()) {
	    			String memberID = rs3.getString(1);
	                int householdID = rs3.getInt(2);
	                String citizenID = rs3.getString(3);
	                String relationship = rs3.getString(4);
	                Date joinDate = rs3.getDate(5);
	                Date leaveDate = rs3.getDate(6);

	                HouseholdMember hm = new HouseholdMember(memberID, householdID, citizenID, relationship, joinDate, leaveDate);
	                listMember.add(hm);
	                System.out.println(hm);
	    		}
	    		
	    		
	    		String sql4 = "SELECT* FROM Residence";
	    		ResultSet rs4 = stmt.executeQuery(sql4);
	    		while (rs4.next()) {
	    			String residenceID = rs4.getString(1);
	                String citizenID = rs4.getString(2);
	                String residenceType = rs4.getString(3);
	                String address = rs4.getString(4);
	                Date startDate = rs4.getDate(5);
	                Date endDate = rs4.getDate(6);
	                String status = rs4.getString(7);

	                Residence r = new Residence(residenceID, citizenID, residenceType, address, startDate, endDate, status);
	                listResidence.add(r);
	                System.out.println(r);
	    		}
	    		
	    		String sql5 = "SELECT* FROM ResidenceHistory";
	    		ResultSet rs5 = stmt.executeQuery(sql5);
	    		while (rs5.next()) {
	                String historyID = rs5.getString(1);
	                String citizenID = rs5.getString(2);
	                String changeType = rs5.getString(3);
	                String oldAddress = rs5.getString(4);
	                String newAddress = rs5.getString(5);
	                Date changeDate = rs5.getDate(6);
	                String note = rs5.getString(7);

	                ResidenceHistory rh = new ResidenceHistory(historyID, citizenID, changeType, oldAddress, newAddress, changeDate, note);
	                listHistory.add(rh);
	                System.out.println(rh);
	    		
	    		}
	    		
	    		
	    		rs1.close();
	            rs2.close();
	            rs3.close();
	            rs4.close();
	            rs5.close();
	            stmt.close();
	          
	            
	    	}
	    	catch(SQLException e){
	    		e.printStackTrace();
	    	}
	    }
	    
	    public void insert(String sql, Object...values) {
	    	try {
	    		PreparedStatement ps = con.prepareStatement(sql);
	    		
	    		for (int i=0; i < values.length; i++) {
	    			ps.setObject(i+1, values[i]);
	    			
	    		}
	    		
	    		int result = ps.executeUpdate();
	    		
	    		if (result>0) {
	    			System.out.println("Add successfully!");
	    		}
	    		ps.close();
	    		
	    	}
	    	catch(SQLException e){
	    		e.printStackTrace();
	    	}
	    }
	    
	    
	    public void delete(String sql, Object...values) {
	    	try {
	    		PreparedStatement ps = con.prepareStatement(sql);
	    		
	    		for (int i=0; i < values.length; i++) {
	    			ps.setObject(i+1, values[i]);
	    		}
	    		
	    		int result = ps.executeUpdate();
	    		
	    		if (result > 0) {
	    			System.out.println("Delete successfully!");
	    		}
	    		else {
	    			System.out.println("No data found!");
	    		}
	    		
	    		ps.close();
	    		
	    	}
	    	catch(SQLException e){
	    		e.printStackTrace();
	    	}
	    }
	    
	    
	    public void deleteByCondition(String tableName, String condition, Object...values) {
	    	try {
	    		String sql = "DELETE FROM " + tableName + "WHERE" + condition ;
	    		PreparedStatement ps = con.prepareStatement(sql);
	    		
	    		for (int i=0; i < values.length; i++) {
	    			ps.setObject(i+1, values[i]);
	    		}
	    		
	    		int result = ps.executeUpdate();
	    		
	    		if (result > 0) {
	    			System.out.println("Delete successfully! (" + result + " row(s) deleted from " + tableName);
	    	
	    		}
	    		else {
	    			System.out.println("No data found matching condition!");
	    			
	    		}
	    		
	    		ps.close();
	    		
	    	}
	    	catch (SQLException e) {
	    		e.printStackTrace();
	    	}
	    }
	    
	    
	    public void update(String sql, Object... values) {
	        try {
	            PreparedStatement ps = con.prepareStatement(sql);

	            for (int i = 0; i < values.length; i++) {
	                ps.setObject(i + 1, values[i]);
	            }

	            int result = ps.executeUpdate();

	            if (result > 0) {
	                System.out.println("Update successfully!");
	            } else {
	                System.out.println("No data found!");
	            }

	            ps.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    
	    public void search(String sql, Object... values) {
	        try {
	            PreparedStatement ps = con.prepareStatement(sql);

	            for (int i = 0; i < values.length; i++) {
	                ps.setObject(i + 1, values[i]);
	            }

	            ResultSet rs = ps.executeQuery();
	            ResultSetMetaData meta = rs.getMetaData();
	            int colCount = meta.getColumnCount();

	            boolean found = false;
	            while (rs.next()) {
	                found = true;
	                for (int i = 1; i <= colCount; i++) {
	                    System.out.print(meta.getColumnName(i) + ": " + rs.getObject(i) + " | ");
	                }
	                System.out.println();
	            }

	            if (!found) {
	                System.out.println("No data found!");
	            }

	            rs.close();
	            ps.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    
	    public static void main(String[] args) {
			ConnectionDB db = new ConnectionDB();
			
			db.insert(
					"INSERT INTO Citizen VALUES (?, ?, ?, ?, ?, ?, ?)" ,
					"048200008882", "Tran Duong ", Date.valueOf("1999-06-20"), true, "Da Lat", "Quan ly", "0905123456"
					);
			
		}
	    
	    
	    
}
