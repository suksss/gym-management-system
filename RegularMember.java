/**
 * The RegularMember class extends GymMember and represents a standard gym member with 
 * an attendance limit, membership plan, pricing, and eligibility for plan upgrades. 
 * It provides methods for marking attendance, upgrading membership plans, reverting 
 * member status, and displaying member details. Members become eligible for an upgrade 
 * upon reaching the attendance limit.
 * 
 * @author Sukrish Shrestha
 * @version 8 May, 2025
 */

class RegularMember extends GymMember 
{
    private final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    //Constructor
    public RegularMember(int id, String name, String location, String phone, String email,
    String gender, String DOB, String membershipStartDate, String referralSource) 
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = "";
    }
    //getters method
    public int getAttendanceLimit() 
    { 
        return attendanceLimit; 
    }
    public boolean isEligibleForUpgrade() 
    { 
        return isEligibleForUpgrade; 
    }
    public String getRemovalReason() 
    {
        return removalReason; 
    }
    public String getReferralSource() 
    { 
        return referralSource; 
    }
    public String getPlan() 
    { 
        return plan; 
    }
    public double getPrice() 
    { 
        return price; 
    }
    /**
     * Marks attendance for the regular member, increments the count,
     * adds 5 loyalty points per attendance, and checks upgrade eligibility
     * against the attendance limit (30). Prints a confirmation message.
     */
    @Override
    public void markAttendance() 
    {
        this.attendance++;
        this.loyaltyPoints += 5;
        checkUpgradeEligibility(); // Check eligibility after updating attendance
        System.out.println("Attendance marked for " + this.name);
    }
    /**
     * Checks whether a regular member has reached the required attendance to qualify for the membership plan upgrades. 
     */
    private void checkUpgradeEligibility() 
    {
        if (this.attendance >= attendanceLimit) 
        {
            this.isEligibleForUpgrade = true;
        }
    }
    //getter method to get the plan price.
    public double getPlanPrice(String plan) 
    {
        switch (plan.toLowerCase()) 
        {
            case "basic":    
                return 6500; 
            case "standard": 
                return 12500;
            case "deluxe":   
                return 18500;
            default:
                System.out.println("Error: Invalid Plan Selected.");
                return -1;  
        }
    }

    /**  
     * Upgrades the member's plan to a new tier (Basic/Standard/Deluxe).  
     * Checks if the member is active and eligible (attendance >= 30).  
     * Updates the plan and price, or returns an error message for invalid cases.  
     * @param newPlan The target plan tier (case-insensitive).  
     * @return A status message indicating success or failure reasons.  
     */  
    public String upgradePlan(String newPlan) 
    {
        if (this.activeStatus == false) 
        {
            return "Cannot upgrade plan. Membership is not active.";
        }
    
        if (this.isEligibleForUpgrade == false) 
        {
            return "Not eligible for upgrade. Attendance must be at least " + attendanceLimit;
        }
    
        if (this.plan.equals(newPlan)) 
        {
            return "You are already on the " + newPlan + " plan.";
        }

        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }

        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded to " + newPlan + " for " + this.name;
    }
    /**  
     * Reverts the regular member to default settings: resets attendance,  
     * loyalty points, plan, and price. Stores the removal reason.  
     * Calls the superclass resetMember() and updates eligibility status.  
     * @param reason The reason for reverting the member.  
     */ 
    public void revertRegularMember(String reason) 
    {
        if (!this.activeStatus && this.attendance == 0 && this.loyaltyPoints == 0) 
        {
            System.out.println("Member " + this.name + " is already reverted.");
            return;
        }

        super.resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = reason;
        System.out.println("Regular member reverted for " + this.name);
    }
    /** 
     * Displays detailed information about the regular member, including  
     * inherited GymMember attributes and plan-specific fields like  
     * current plan, price, and removal reason (if applicable).  
     */ 
    @Override
    public void display() 
    {
        super.display();
        System.out.println("Plan: " + this.plan);
        System.out.println("Price: " + this.price);
        if (!this.removalReason.isEmpty()) 
        {
            System.out.println("Removal Reason: " + this.removalReason);
        }
    }
}