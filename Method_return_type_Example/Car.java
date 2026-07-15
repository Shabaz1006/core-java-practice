public class Car {

public int getModelYear(){
return 2012;
}

public double getPrice() {
return 2000000;
}

public boolean isAccidental() {
return false;
}

public String getCarName() {
return "Car name is Maruthi Swift";
}

public char getFuelType() {
return 'P';
}

public long getChassisNumber() {
return 1234567890123L;
}

public float getMileage() {
return 15.45f;
}

public void honk() {
System.out.println("Beep Beep!");
}

public static void main(String []args) {

Car c3 = new Car();
System.out.println(c3.getModelYear());
System.out.println(c3.getPrice());
System.out.println(c3.isAccidental());
System.out.println(c3.getCarName());
System.out.println(c3.getFuelType());
System.out.println(c3.getChassisNumber());
System.out.println(c3.getMileage());
c3.honk();

}
}