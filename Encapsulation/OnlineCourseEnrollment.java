/*
Question 19:
Design a class for an Online Course Enrollment system. Each course has a course name and a price. There's a shared constant platform fee percentage (say 2%, fixed, never changes) applied to every enrollment. Track total enrollments and total revenue (including platform fee) across all courses. Provide a method to apply a discount to a specific course's price — but only if the discount percentage is between 0 and 50 (inclusive); otherwise print an error and don't apply it.
*/

public class OnlineCourseEnrollment {

		private String courseName;
		private double price;
		private static final double PLATFORM_FEE = 0.02;
		private static int totalEnrollment = 0;
		private static double totalRevenue = 0.0;
	
		public OnlineCourseEnrollment(String courseName, double price) {
            this.courseName = courseName;
            this.price = price + (price * PLATFORM_FEE);   // ✅ calculate and store final price
      
            totalEnrollment = totalEnrollment + 1;
            totalRevenue = totalRevenue + this.price;   // ✅ add the FULL final price to revenue
			
			System.out.println("\nNew course created ****************");
}
		
		public String getCourseName(){
			return courseName;
		}
		
		public double getPrice(){
			return price;
		}
		
		public int getTotalEnrollment(){
			return totalEnrollment;
		}
		
		public double getTotalRevenue(){
			return totalRevenue;
		}
		
		public void applyDiscount(double discountPercent) {
			if (discountPercent >= 0 && discountPercent <= 50) {
		price = price - (price * discountPercent / 100);
        System.out.println("Discount applied! New price: " + price);
		} else {
		System.out.println("Invalid discount percentage!");
		}
		}
		
		public static void main(String []args) {
			
			OnlineCourseEnrollment c1 = new OnlineCourseEnrollment("java", 100023.00);
			
			System.out.println("You have Enrolled to the course Name: " + c1.getCourseName()  + "\nPrice of the Course Name is: " +c1.getPrice() + "\nOnline Total Enrollment is so far: " + c1.getTotalEnrollment() + "\nTotal Revinue so far is: " + c1.getTotalRevenue()); 
			
			c1.applyDiscount(10);
			
			OnlineCourseEnrollment c2 = new OnlineCourseEnrollment("java", 100023.00);
			
			System.out.println("You have Enrolled to the course Name: " + c2.getCourseName()  + "\nPrice of the Course Name is: " +c2.getPrice() + "\nOnline Total Enrollment is so far: " + c2.getTotalEnrollment() + "\nTotal Revinue so far is: " + c2.getTotalRevenue()); 
			
			c2.applyDiscount(49.99);
			c2.applyDiscount(51);
			
		}
}