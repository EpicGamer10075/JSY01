package org.unocapstone.dragonslair;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.Date;
import java.time.LocalDate;

import java.util.ArrayList;

import org.unocapstone.dragonslair.Log;

/**
 * This class provides a way to create a database for the application.
 */
public class CreateDB {
    static Settings settings = new Settings();
    public static void main(String args[]) {
        CreateDB cdb = new CreateDB();
		cdb.convertCustomers();
        System.out.println("CreateDB finished.");
        Log.LogEvent("Database Created", "Created a new database at: " + settings.getSetting("dbLocation") + ";create=true");
    }

    /**
     * Creates an embedded Apache Derby database with the specified schema.
     */
    void go() {
        System.out.println("Creating embedded DB");

        Connection conn = null;
        Statement s = null;

        try {
            String dbName = "derbyDB";
            // (old) NOTE: This is the install location of the database, hardcoding to work on my machine now.
            // (old) We will need to change this in the future.
        
            // I think dbLocation must've been added by a different group.
            conn = DriverManager.getConnection("jdbc:derby:" + settings.getSetting("dbLocation") + ";create=true");

            System.out.println("Connected to db " + dbName);
            conn.setAutoCommit(false);

            s = conn.createStatement();
            s.execute("""
                    CREATE TABLE Customers
                    (
                        CustomerID int NOT NULL GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
                        FirstName varchar(255),
                        LastName varchar(255),
                        Phone varchar(255),
                        Email varchar(255),
                        Notes varchar(255),
                        DELINQUENT boolean default false not null,
                        DateRemoved DATE,
                        PRIMARY KEY (CustomerID),
						DateCreated DATE,
						DateLastFlagged DATE
                    )""");
            System.out.println("Created table Customer");

            s.execute("""
                    CREATE TABLE Titles
                    (
                        TitleID int NOT NULL GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
                        Title varchar(255),
                        Price int,
                        Notes varchar(8000),
                        FLAGGED boolean default false not null,
                        DATE_FLAGGED date,
                        ISSUE_FLAGGED int,
                        Tags varchar(1024),
                        Aliases varchar(1024),
                        ProductId varchar(255),
                        DateCreated date,
                        PRIMARY KEY (TitleID)
                    )""");
            System.out.println("Created table Title");

            s.execute("""
                    CREATE TABLE CustomerTitles
                    (
                        CustomerID int NOT NULL REFERENCES Customers(CustomerID),
                        TitleID int NOT NULL REFERENCES Titles(TitleID),
                        DateAdded date,
                        DateRemoved date,
                        PRIMARY KEY (CustomerID, TitleID)
                    )""");
            System.out.println("Created table CustomerTitles");

            s.execute("""
                    CREATE TABLE Orders
                    (
                        CustomerID int REFERENCES Customers(CustomerID),
                        TitleID int REFERENCES Titles(TitleID),
                        Quantity int,
                        Issue int
                    )""");
            System.out.println("Created table Order");

            s.execute("""
                    CREATE TABLE TagOrders
                    (
                        CUSTOMERID int REFERENCES Customers(CustomerID),
                        AND_INCLUDE_TAGS varchar(1024),
                        OR_INCLUDE_TAGS varchar(1024),
                        EXCLUDE_TAGS varchar(1024),
                        Quantity int,
                        Issue int
                    )""");
            System.out.println("Created table TagOrders");

            conn.commit();
            System.out.println("Committed the transaction");

//            try {
//                DriverManager.getConnection("jdbc:derby:;shutdown=true");
//            } catch (SQLException se) {
//                if (((se.getErrorCode() == 50000)
//                        && ("XJ015".equals(se.getSQLState())))) {
//                    System.out.println("Derby shut down normally");
//                } else {
//                    System.out.println("Derby did not shut down normally");
//                    se.printStackTrace();
//                }
//            }
        } catch (SQLException sqle) {
            Log.LogEvent("SQL Exception", sqle.getMessage());
            sqle.printStackTrace();
        }
//        finally {
//            //Cleanup
//            try {
//                if (s != null) {
//                    s.close();
//                    s = null;
//                }
//            } catch (SQLException sqle) {
//                sqle.printStackTrace();
//            }
//            try {
//                if (conn != null) {
//                    conn.close();
//                    conn = null;
//                }
//            } catch (SQLException sqle) {
//                sqle.printStackTrace();
//            }
//        }
    }
	
	void convertCustomers() {
        System.out.println("Converting Customers DB");

        try {
            String dbName = "derbyDB";

            Connection conn = DriverManager.getConnection("jdbc:derby:" + settings.getSetting("dbLocation") + ";create=true");

            System.out.println("Connected to db " + dbName);
            conn.setAutoCommit(false);
			
			Statement s = conn.createStatement();
			//s.execute("ALTER TABLE Customers ADD dateCreated DATE"); //DEFAULT '2025-11-11'
			//s.execute("ALTER TABLE Customers ADD dateLastFlagged DATE");
			
			ResultSet results = s.executeQuery("select * from Customers ORDER BY LASTNAME");
			while (results.next()) {
                int customerId = results.getInt(1);
                String firstName = results.getString(2);
                String lastName = results.getString(3);
                String phone = results.getString(4);
                String email = results.getString(5);
                String notes = results.getString(6);
                boolean delinquent = results.getBoolean(7);
				Date dateRemoved = results.getDate(8);
				String dateCreated;
				String dateLastFlagged;
				if( results.getDate(9) != null ){
					dateCreated = results.getDate(9).toString();
				}else{
					dateCreated = "null";
				}
				if( results.getDate(10) != null ){
					dateLastFlagged = results.getDate(10).toString();
				}else{
					dateLastFlagged = "null";
				}
				Log.LogEvent("Customer Converted", "Converted Customer - " + firstName + " " + lastName + " - phone: " + phone + " - email: " + email + " - notes:" + notes + " - dateCreated:" + dateCreated.toString() + " - dateLastFlagged:" + dateLastFlagged.toString());
			}

            conn.commit();
            System.out.println("Committed the transaction");
        } catch (SQLException sqle) {
            Log.LogEvent("SQL Exception", sqle.getMessage());
            sqle.printStackTrace();
        }

    }
}

