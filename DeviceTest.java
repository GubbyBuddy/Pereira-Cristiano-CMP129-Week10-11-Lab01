import java.util.ArrayList;

public class DeviceTest {
    public static void main(String[] args) {
        Device phone1 = new Smartphone("Apple", "iphone 13", 4);
        Device phone2 = new Smartphone("Samsung", "Galaxy S23", 6);
        Device laptop1 = new Laptop("Dell", "XPS", "Intel Core i7");
        Device laptop2 = new Laptop("Apple", "MacBook Air", "Apple M5");
        ArrayList<Device> devices = new ArrayList<>();
        devices.add(phone1);
        devices.add(phone2);
        devices.add(laptop1);
        devices.add(laptop2);
        System.out.println("Electronic Devices");
        for (Device device : devices) {
            device.turnOn();
            System.out.println();
        }
    }
}
