/*
Question 18:
Design a class for a Warehouse Package Tracking system. Each package has a tracking ID and a weight (in kg). 
There's a shared static counter for total packages processed and total weight processed (across all packages). 
If a package's weight is entered as 0 or negative, correct it silently to 1 kg (assume minimum billing weight) instead of rejecting it.
Provide a method to mark a package as "delivered" that reduces a shared "packages in transit" counter by 1 (starts equal to total packages processed) — but only if there are packages still in transit; otherwise print an error.
*/

public class WarehousePackageTracking {

private String trackingId;                     // instance
private double weight;                          // instance
private static int totalPackagesProcessed = 0;  // static
private static double totalWeightProcessed = 0.0; // static
private static int packagesInTransit = 0;       // static — NEW, needed for markDelivered()

	public WarehousePackageTracking(String trackingId, double weight) {
		this.trackingId = trackingId;
		if(weight <= 0) {
		this.weight = 1;
						} else {
		this.weight = weight;
								}
		totalPackagesProcessed = totalPackagesProcessed + 1;
		totalWeightProcessed = totalWeightProcessed + this.weight;
		packagesInTransit = packagesInTransit + 1;
																	}
		
		public static int gettotalPackagesProcessed(){
		return totalPackagesProcessed;
		}
		
		public static double gettotalWeightProcessed(){
		return totalWeightProcessed;
		}
		
		public static int getpackagesInTransit(){
		return packagesInTransit;
		}

    public void markDelivered() {
            if (packagesInTransit > 0) {
                packagesInTransit = packagesInTransit - 1;
            } else {
                System.out.println("No packages currently in transit!");
            }
        }
		
	public static void main(String []args){
		
		WarehousePackageTracking w1 =  new WarehousePackageTracking("AAAC", 2.0);
		
		
		System.out.println("Package1 details, Total Packages Processed: " + w1.gettotalPackagesProcessed() + " total Weight Processed is: " + w1.gettotalWeightProcessed() + " Packages In Transit: " + w1.getpackagesInTransit());
		
		WarehousePackageTracking w2 =  new WarehousePackageTracking("BBBC", 0.5);
		
		System.out.println("Package1 details, Total Packages Processed: " + w2.gettotalPackagesProcessed() + " total Weight Processed is: " + w2.gettotalWeightProcessed() + " Packages In Transit: " + w2.getpackagesInTransit());
		
		WarehousePackageTracking w3 =  new WarehousePackageTracking("BBBC", -0.5);
		System.out.println("Package1 details, Total Packages Processed: " + w3.gettotalPackagesProcessed() + " total Weight Processed is: " + w3.gettotalWeightProcessed() + " Packages In Transit: " + w3.getpackagesInTransit());
		
		w1.markDelivered();
		w2.markDelivered();
		w3.markDelivered();
		w1.markDelivered();   // should now fail — nothing left in transit

		System.out.println("Packages In Transit after deliveries: " + WarehousePackageTracking.getpackagesInTransit());
		
		}


}