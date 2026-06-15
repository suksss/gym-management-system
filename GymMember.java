/**
 * The GymMember class represents a generic gym member with attributes such as ID, name, 
 * contact details, gender, date of birth, membership start date, attendance, loyalty points, 
 * and membership status. It provides methods to manage membership activation, deactivation, 
 * attendance tracking, and resetting member details. This class is 
 * and requires 
 * subclasses to implement the markAttendance() method.
 * 
 * @author Sukrish Shrestha
 * @version 8 May, 2025
 */
abstract class GymMember 
{
    //instance variables as within class outside method.
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    protected boolean deactiveStatus;
    // Constructors
    public GymMember(int id, String name, String location, String phone, String email,
    String gender, String DOB, String membershipStartDate) 
    {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
        this.activeStatus = false;
    }
    // Getter method aka. accessor method.
    public int getId() 
    { 
        return id; 
    }
    public String getName() 
    { 
        return name; 
    }
    public String getLocation() 
    { 
        return location; 
    }
    public String getPhone() 
    { 
        return phone; 
    }
    public String getEmail() 
    { 
        return email; 
    }
    public String getGender() 
    { 
        return gender; 
    }
    public String getDOB() 
    { 
        return DOB; 
    }
    public String getMembershipStartDate() 
    { 
        return membershipStartDate; 
    }
    public int getAttendance() 
    { 
        return attendance; 
    }
    public double getLoyaltyPoints() 
    { 
        return loyaltyPoints; 
    }
    public boolean isActiveStatus() 
    { 
        return activeStatus; 
    }
    /**
     * Updates the active status of membership of the gym member either active or inactive based on the given Boolean parameter.
     */    
    public void set_ActiveStatus(boolean activeStatus)
    {
        this.activeStatus= activeStatus;
    }
    /**
    * Abstract method to mark attendance for a member.
    * Must be implemented by subclasses to increment attendance count
    * and update loyalty points based on member type (Regular/Premium).
    */
    public abstract void markAttendance(); 
    /**
     * Activates the member's membership by setting activeStatus to true.  
     * Prints a confirmation message with the member's ID and name.  
     */  
    public void activateMembership() 
    {
        this.activeStatus = true;
        System.out.println("Membership sucessfully activated for "
        + this.id + " " + this.name);
    }
    /**  
     * Deactivates the member's membership if currently active.  
     * Sets activeStatus to false and prints a status message.  
     * If already inactive, informs the user via console.  
     */ 
    public void deactivateMembership() 
    {
        if (this.activeStatus) 
        {
            this.activeStatus = false;
            System.out.println("Membership sucessfully deactivated for " + this.id + " " + this.name);
        } 
        else 
        {
            System.out.println("Membership is already deactivated for " + this.id + " " + this.name);
        }
    }
    /**  
     * Resets member data to default values: deactivates membership,  
     * resets attendance and loyalty points to zero.  
     * Prints a confirmation message with the member's ID and name.  
     */
    public void resetMember() 
    {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        System.out.println("Member sucessfully reset for " + this.id + " " +  this.name);
    }
    /** 
     * Displays member details to the console, including ID, name, contact info,  
     * dates, attendance, loyalty points, and active status.  
     * Intended for debugging or command-line monitoring.  
     */  
    public void display() 
    {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Location: " + this.location);
        System.out.println("Phone: " + this.phone);
        System.out.println("Email: " + this.email);
        System.out.println("Gender: " + this.gender);
        System.out.println("DOB: " + this.DOB);
        System.out.println("Membership Start Date: " + this.membershipStartDate);
        System.out.println("Attendance: " + this.attendance);
        System.out.println("Loyalty Points: " + this.loyaltyPoints);
        System.out.println("Active Status: " + this.activeStatus);
    }
}