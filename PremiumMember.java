/**
 * The PremiumMember class extends GymMember and represents a premium-tier gym member 
 * with exclusive benefits such as a personal trainer, higher loyalty points per 
 * attendance, and eligibility for discounts upon full payment. It includes methods 
 * for processing payments, calculating discounts, reverting membership status, 
 * and displaying premium member details.
 * 
 * @author Sukrish Shrestha
 * @version 8 March, 2025
 */

class PremiumMember extends GymMember 
{
    private final double premiumCharge = 50000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    //constructor
    public PremiumMember(int id, String name, String location, String phone, String email,
    String gender, String DOB, String membershipStartDate, String personalTrainer) 
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }
    //getter methods
    public double getPremiumCharge() 
    { 
        return premiumCharge; 
    }
    public String getPersonalTrainer() 
    { 
        return personalTrainer; 
    }
    public boolean isFullPayment() 
    { 
        return isFullPayment; 
    }
    public double getPaidAmount() 
    { 
        return paidAmount; 
    }
    public double getDiscountAmount() 
    { 
        return discountAmount; 
    }
    /**
     * Records the attendance of the premium member
     * adds 10 loyalty points to their account per attendance 
     * This method overrides the method from the parent class.
     */
    @Override
    public void markAttendance() 
    {
        this.attendance++;
        this.loyaltyPoints += 10; 
        System.out.println("Attendance marked for " + this.name);
    }
    /**
     * Processes a payment toward the premium charge.
     * Updates paidAmount and checks if full payment is reached.
     * @param amount The payment amount to be applied.
     * @return A status message indicating success, remaining balance,
     * or errors for invalid amounts/overpayments.
     */
    public String payDueAmount(double amount) 
    {
        if (this.isFullPayment) 
        {
            return "Payment already completed for " + this.name;
        }

        if (amount <= 0) 
        {
            return "Invalid payment amount.";
        }

        double newTotal = this.paidAmount + amount;
        if (newTotal > premiumCharge) 
        {
            return "Payment exceeds required amount. Please pay only " + (premiumCharge - this.paidAmount);
        }

        this.paidAmount = newTotal;
        if (this.paidAmount == premiumCharge) 
        {
            this.isFullPayment = true;
        }

        return "Payment successful. Remaining amount: " + (premiumCharge - this.paidAmount);
    }
    /**  
     * Calculates a 10% discount on the premium charge if full payment is completed.  
     * Updates discountAmount and prints the result to the console.  
     */  
    public void calculateDiscount() 
    {
        if (this.isFullPayment==true) 
        {
            this.discountAmount = 0.1 * premiumCharge;
            System.out.println("Discount calculated : " + this.discountAmount);
        } 
        else 
        {
            this.discountAmount = 0;
            System.out.println("No discount available. Payment not completed.");
        }
    }
    /**  
     * Reverts the premium member to default settings: resets attendance,  
     * loyalty points, payment status, and removes personal trainer.  
     * Calls the superclass resetMember() and clears premium-specific fields.  
     */ 
    public void revertPremiumMember() 
    {
        if (!this.activeStatus && this.paidAmount == 0 && this.discountAmount == 0) 
        {
            System.out.println("Member " + this.name + " is already reverted.");
            return;
        }

        super.resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
        System.out.println("Premium member reverted for " + this.name);
    }
    /**  
     * Displays detailed information about the premium member, including  
     * inherited GymMember attributes and premium-specific fields like  
     * personal trainer, payment status, and discount amount (if applicable).  
     */
    @Override
    public void display() 
    {
        super.display();
        System.out.println("Personal Trainer: " + this.personalTrainer);
        System.out.println("Paid Amount: " + this.paidAmount);
        System.out.println("Full Payment: " + this.isFullPayment);
        System.out.println("Remaining Amount: " + (premiumCharge - this.paidAmount));
        if (this.isFullPayment) 
        {
            System.out.println("Discount Amount: " + this.discountAmount);
        }
    }
}
