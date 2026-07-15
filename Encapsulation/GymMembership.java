/*
Question 17:
Design a class for a Gym Membership system. Each member has a name and a membership type (e.g., "Basic", "Premium"). The gym has one name, shared by all members. Track the total number of members registered. When registering a new member, if the membership type entered is invalid (only "Basic" or "Premium" allowed), reject it and print an error — don't create a broken membership. Provide a way to check a member's details and the gym's total member count.

class GymMembership

Fields: memberName instance , membershipType instance, gymName static, totalMembersRegistered static

constructor name and membershipType

method getTotalMembersRegistered()

main 
Provide a way to check a member's details and the gym's total member count.
*/

public class GymMembership {
	
		private String memberName;
		private String membershipType;
		private static String gymName = "Shabaz Gym";
		private static int totalMembersRegistered = 0;
		
		public GymMembership(String memberName, String membershipType) {
				this.memberName = memberName;
				
				if(membershipType.equals("Basic") || membershipType.equals("Premium")){
				this.membershipType = membershipType;
				
				totalMembersRegistered = totalMembersRegistered + 1;
				
				} else {
				this.membershipType = "Not Assigned";
				System.out.println("Don't create a broken membership");
				}
				
				
		}
		
		public String getMemberName() {
        return memberName;
        }
        public String getMembershipType() {
        return membershipType;
        }
		
		public static int getTotalMembersRegistered(){
		return totalMembersRegistered;
		}
		
			
		public static void main(String []args){
		
		GymMembership g1 = new GymMembership("Shabaz", "Basic");
		GymMembership g2 = new GymMembership("Fayuma", "Premium");
		GymMembership g3 = new GymMembership("Umme Kulsum", "Ultra Premium");
		GymMembership g4 = new GymMembership("Aqsa Fatima", "Premium Pro");
		
		System.out.println("1st Member name is: " + g1.getMemberName() + ", Membership Type is: " + g1.getMembershipType() + ", Total Members Registered so far: " + GymMembership.totalMembersRegistered);
		
		System.out.println("1st Member name is: " + g2.getMemberName() + ", Membership Type is: " + g2.getMembershipType() + ", Total Members Registered so far: " + GymMembership.totalMembersRegistered);
		
		System.out.println("1st Member name is: " + g3.getMemberName() + ", Membership Type is: " + g3.getMembershipType() + ", Total Members Registered so far: " + GymMembership.totalMembersRegistered);
		
		
		System.out.println("1st Member name is: " + g4.getMemberName() + ", Membership Type is: " + g4.getMembershipType() + ", Total Members Registered so far: " + GymMembership.totalMembersRegistered);		
		}			
}