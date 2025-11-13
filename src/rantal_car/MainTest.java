package rantal_car;


public class MainTest{
    public static void main(String[] args) {
        CarRentalSystem rentalSystem = new CarRentalSystem();

        Car car1 = new Car("C001", "Maruti Suzuki", "Swift", 130.0); // Different base price per day for each car
        Car car2 = new Car("C002", "Hyundai", "Creta", 200.0);
        Car car3 = new Car("C003", "Tata Motors", "Nexon", 170.0);
        Car car4 =new Car("C004", "Mahindra", "XUV700", 190);
        Car car5 = new Car("C005", "Honda", "City", 180);
        Car car6 = new Car("C006", "Toyota", "Innova Crysta",250);
        Car car7 = new Car("C007", "Kia", "Seltos", 120);
        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);
        rentalSystem.addCar(car4);
        rentalSystem.addCar(car5);
        rentalSystem.addCar(car6);
        rentalSystem.addCar(car7);

        rentalSystem.menu();
    }
}
