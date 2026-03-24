package classiMie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MySQL {
	
	private String dbhost;
	private String dbport;
	private String dbname;
	private String dbusername;
	private String dbpassword;
	
	private Connection dbConn;
	private String errorString;
	private Statement stmt;
	private PreparedStatement pstmt;
	private ResultSet rs;
	private Integer lastInsertId;
	private Integer affectedRows;
	
	
	public MySQL(String dbhost, String dbport, String dbname, String dbusername, String dbpassword)
	{
		this.dbhost = dbhost;
        this.dbport = dbport;
        this.dbname = dbname;
        this.dbusername = dbusername;
        this.dbpassword = dbpassword;
        this.dbConn = null;
        this.errorString = "";
        this.connect();
	}
	
	public MySQL()
	{
		this.dbhost = null;
		this.dbport = null;
		this.dbname = null;
		this.dbusername = null;
		this.dbpassword = null;
		this.dbConn = null;
		this.errorString = "";
	}
	
	public String getErrorString() {
		return errorString;
	}
	
	private void SetError(String error) {
		this.errorString = error;
	}
	
	private void CleanErrorString() {
		this.errorString = null;
	}
	
	public boolean connect() {
		this.CleanErrorString();
		try
		{
			String connectionString = "jdbc:mysql://" + this.dbhost + ":" + this.dbport + "/" + this.dbname;
			this.dbConn = java.sql.DriverManager.getConnection(connectionString, this.dbusername, this.dbpassword);
			return true;
		}
		catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
		
	}
	
	public boolean isConnected() {
		this.CleanErrorString();
		try {
			if (this.dbConn == null) return false;
			return this.dbConn.isValid(0);
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
	}
	
	public String getDbhost() {
		return dbhost;
	}

	public void setDbhost(String dbhost) {
		this.dbhost = dbhost;
	}

	public String getDbport() {
		return dbport;
	}

	public void setDbport(String dbport) {
		this.dbport = dbport;
	}

	public String getDbname() {
		return dbname;
	}

	public void setDbname(String dbname) {
		this.dbname = dbname;
	}

	public String getDbusername() {
		return dbusername;
	}

	public void setDbusername(String dbusername) {
		this.dbusername = dbusername;
	}

	public String getDbpassword() {
		return dbpassword;
	}

	public void setDbpassword(String dbpassword) {
		this.dbpassword = dbpassword;
	}
	
	public void Close()
	{
		this.CleanErrorString();
		try {
			if (this.dbConn != null && !this.dbConn.isClosed()) {
				this.dbConn.close();
			}
		} catch (SQLException e) {
			this.SetError(e.getMessage());
		}
	}
	
	public Connection getDbConn() {
		return dbConn;
	}
	
	
	
	public boolean first()
	{
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return false;
			this.rs.first();
			return true;
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
	}
	
	public boolean next() {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return false;
			return this.rs.next();
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
	}
	
	public boolean previous() {
		this.CleanErrorString();
		if (this.rs == null) {
			this.SetError("ResultSet non inizializzato");
			return false;
		} else {
			try {
				return this.rs.previous();
			} catch (SQLException e) {
				this.SetError(e.getMessage());
				return false;
			}
		}
	}
	
	public boolean last() {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return false;
			this.rs.last();
			return true;
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
	}
	
	public boolean absolute(int row) {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return false;
			return this.rs.absolute(row);
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
	}
	
	public boolean seek(int row) {
		return this.absolute(row);
	}
	
	public Integer getRowsCount() {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return null;
			Integer actualpos = this.getRowNumber();
			this.rs.last();
			Integer rowcount = this.rs.getRow();
			if (actualpos == 0)
				this.rs.beforeFirst();
			else
				this.rs.absolute(actualpos);
			return rowcount;
			
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return null;
		}
	}
	
	public Integer getRowNumber() {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return null;
			return this.rs.getRow();
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return null;
		}	
	}
	
	public String getString(String field) {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return null;
			return this.rs.getString(field);
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return null;
		}
	}
	
	public Integer getInt(String field) {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return null;
			return this.rs.getInt(field);
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return null;
		}
	}
	
	public Double getDouble(String field) {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return null;
			return this.rs.getDouble(field);
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return null;
		}
	}
	
	public Boolean getBoolean(String field) {
		this.CleanErrorString();
		try {
			if (this.rs == null)
				return null;
			return this.rs.getBoolean(field);
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return null;
		}
	}
	
	public boolean SelectQuery(String sql) {
		this.CleanErrorString();
		try {
				this.stmt = this.dbConn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
				this.rs = this.stmt.executeQuery(sql);
				this.rs.first();
				return true;
		}
		catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}		
	}
	
	
	
	public boolean SelectProtectQuery(String sql, Object[] values)
	{
		// "SELECT * FROM tabella WHERE campo1 = ? AND campo2 = ?"
		this.CleanErrorString();
		try {
			
			this.pstmt = this.dbConn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			
			
			if (values != null) {
				for (int i = 0; i < values.length; i++) {
					this.pstmt.setObject(i + 1, values[i]);					
				}
			}
			
			this.rs = this.pstmt.executeQuery();
			if (this.rs != null) {
				if (this.getRowsCount() > 0)
				{
					this.rs.first();
				}
			}
			return true;
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
	}
	
	public boolean UpdateProtectedQuery(String query, Object[] values) {		
		this.affectedRows = 0;
		this.CleanErrorString();
		try {
			this.pstmt = this.dbConn.prepareStatement(query);
			if (values != null) {
				for (int i = 0; i < values.length; i++) {
					this.pstmt.setObject(i + 1, values[i]);
				}
			}
			this.affectedRows = this.pstmt.executeUpdate();
			
			return true;
		} catch (SQLException e) {
			this.SetError(e.getMessage());
			return false;
		}
	}
	
	public boolean InsertProtectedQuery(String query, Object[] values) {
		this.affectedRows = 0;
        this.CleanErrorString();
        try {
            this.pstmt = this.dbConn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            if (values != null) {
                for (int i = 0; i < values.length; i++) {
                    this.pstmt.setObject(i + 1, values[i]);
                }
            }
            this.affectedRows = this.pstmt.executeUpdate();
            
            if (this.affectedRows > 0){
            	ResultSet generatedKeys = this.pstmt.getGeneratedKeys();
            	if (generatedKeys.next()) {
            		// Restituisci l'ID generato
            		this.lastInsertId = generatedKeys.getInt(1);
            	} else {
            		this.SetError("Nessuna chiave generata.");
            		this.lastInsertId = null;
            	}                
            }
            return affectedRows > 0;
        } catch (SQLException e) {
            this.SetError(e.getMessage());
            return false;
        }
    }
	
	public boolean DeleteProtectedQuery(String query, Object[] values) {
		this.affectedRows = 0;
		return this.UpdateProtectedQuery(query, values);
	}
	
	public Integer getLastInsertId() {
		return this.lastInsertId;
	}
	
	public boolean InsertQuery(String query) {
		this.affectedRows = 0;
		return this.InsertProtectedQuery(query, new Object[] {});
	}
	
	public boolean UpdateQuery(String query) {
		this.affectedRows = 0;
		return this.UpdateProtectedQuery(query, new Object[] {});
	}
	
	public boolean DeleteQuery(String query) {
		this.affectedRows = 0;
		return this.DeleteProtectedQuery(query, new Object[] {});
	}
	
	public Integer getAffectedRows() {
		return this.affectedRows;
	}
}
