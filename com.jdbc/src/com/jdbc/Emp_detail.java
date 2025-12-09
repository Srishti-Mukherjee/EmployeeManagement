package com.jdbc;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Emp_detail{

	String name=new String();
	int age=0;
	int sal=0;
	String des;
	static Scanner sc=new Scanner(System.in);
	
	
		
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		int choice;
		Emp_detail t= new Emp_detail();
		boolean loop=true;
		
		while(loop) {
			System.out.println("1. Create ");
			System.out.println("2. Display ");
			System.out.println("3. Raise salary ");
			System.out.println("4. Exit ");
			choice=sc.nextInt();
			
			switch(choice){
			case 1:
				t.createEmp();
				break;
				
			case 2:
				t.displayEmp();
				break;
			case 3:
				t.raiseSalary();
				break;
			case 4:
				System.out.println("Exit program");
				System.exit(0);
			}
			
		}
		
		
	}
	
	public static String validateName() {
		//sc.nextLine();
		boolean namevalid=false;
		while(!namevalid) {
			System.out.println("Enter name: ");
			String name=sc.nextLine().trim();
			StringBuilder sb=new StringBuilder(name);
			int count=0;
			for(int i=0;i<sb.length();i++) {
				if(sb.charAt(i)==' ') {
					count++;
				}
			}
			if(count<=2) {
				namevalid=true;
				return name;
			}
			else {
				System.out.println("Invalid name (Enter Again)");
			}
		}
		return null;
		
	}
	
	private static int validateAge() {
		boolean agevalid=false;
		while(!agevalid) {
			try {
				System.out.println("Enter age: ");
				int age=sc.nextInt();
				sc.nextLine();
				if(age>=20 && age<=60) {
					agevalid=true;
					return age;
				}
				else {
					System.out.println("Invalid age (Enter Again)");
				}
			}catch(Exception e) {
				System.out.println("Enter a valid number ");
				sc.nextLine();
			}
		}
		return 0;
	}
	
	public static String validateDesignation() {
		//sc.nextLine();
		while(true) {
			System.out.println("Enter Designation : ");
			System.out.println("Lists of deignation ");
			System.out.println("P - Programmer ");
			System.out.println("M - Manager ");
			System.out.println("T - Tester ");
			String des=sc.nextLine().trim();
			if(des.equalsIgnoreCase("Programmer") || des.equalsIgnoreCase("Manager") || des.equalsIgnoreCase("Tester")) {
				return des;
			}
			else {
				System.out.println("Invalid Designation ");
			}
		}
		
		
	}

	public static double getSalary(String des){
		if(des.equalsIgnoreCase("Programmer")) {
			return 20000;
		}
		else if(des.equalsIgnoreCase("Manager")) {
			return 25000;
		}
		else if(des.equalsIgnoreCase("Tester")) {
			return 15000;
		}
		return 0;
	}
	
	public static void createEmp() {
		 while(true) {
			 String name=validateName();
			 int age=validateAge();
			 String des=validateDesignation();
			 double salary=getSalary(des);
			 
			 System.out.println("Entered details ");
			 System.out.println("Name	: "+name);
			 System.out.println("Age	: "+age);
			 System.out.println("Designation	: "+des);
			 System.out.println("Salary		: "+salary);
			 System.out.println("---------------------------- ");
			 
			 //sc.nextLine();
			 System.out.println("D you want to make any changes? (Y/N)");
			 String change=sc.nextLine().trim();
			 
			 if(change.equalsIgnoreCase("y")) {
				 continue;
			 }
			 
			 try(Connection con=DatabaseConnection.getConnection()){
				 PreparedStatement ch=con.prepareStatement("SELECT * FROM employee WHERE name=?");
				 ch.setString(1, name);
				 ResultSet rs=ch.executeQuery();
				 if(rs.next()) {
					 System.out.println("Employee already exists");
					 return;
				 }
				 
				 PreparedStatement ps=con.prepareStatement("INSERT INTO employee(name,age,designation,salary) VALUES (?,?,?,?)");
				 ps.setString(1, name);
				 ps.setInt(2, age);
				 ps.setString(3, des);
				 ps.setDouble(4, salary);
				 
				 ps.executeUpdate();
				 System.out.println("Employee created successfully");
			 }
			 catch(Exception e) {
				 System.out.println("DB Error "+e.getMessage());
			 }
			 break;
		}
	}
	
	public static void displayEmp(){
		 try(Connection con=DatabaseConnection.getConnection()){
			 PreparedStatement ps=con.prepareStatement("SELECT * FROM employee ORDER BY id");
			 ResultSet rs=ps.executeQuery();
			 System.out.println("----------All employees-----------");
			 
			 boolean found=false;
			 while(rs.next()) {
				 found=true;
				 System.out.println("ID         : "+rs.getInt("id"));
				 System.out.println("Name       : "+rs.getString("name"));
				 System.out.println("Age        : "+rs.getInt("age"));
				 System.out.println("Designation: "+rs.getString("designation"));
				 System.out.println("Salary     : "+rs.getDouble("salary"));
			 }
			 if(!found) {
				 System.out.println("No employee found");
			 }
		 }catch(Exception e) {
			 System.out.println("DB Error in display"+e.getMessage());
		 }
	}
	
	public static void raiseSalary() {
		//sc.nextLine();
		System.out.println("Enter employee name to raise salary : ");
		String name=sc.nextLine().trim();
		try(Connection con=DatabaseConnection.getConnection()){
			PreparedStatement ch=con.prepareStatement("SELECT salary FROM employee WHERE name=?");
			ch.setString(1, name);
			ResultSet rs=ch.executeQuery();
			if(!rs.next()) {
				System.out.println("Employee not found");
				return;
			}
			
			double old_sal=rs.getDouble("salary");
			System.out.println("Enter raise percentage : ");
			double per=sc.nextDouble();
			if(per<1 && per>10) {
				System.out.println("Invalid Percentage.(1-10) (Enter Again)");
			}
			
			double new_sal=old_sal+(old_sal*per/100);
			PreparedStatement ps=con.prepareStatement("UPDATE employee SET salary=? WHERE name=?");
			ps.setDouble(1, new_sal);
			ps.setString(2, name);
			ps.executeUpdate();
			System.out.println("Salary updated successfully");
		}catch(Exception e) {
			System.out.println("DB Errror: "+e.getMessage());
		}
	}

}

