public class Main {
    public static void main(String[] args) {
        Device[] devices = {
                new SmartPhone(1, "Iphone"),
                new Laptop(2, "Lenovo"),
                new Television(3, "Samsung smart TV")
        };

        for (Device device : devices) {
            device.turnOn();
            device.turnOff();

            if (device instanceof Connectable) {
                Connectable connectable = (Connectable) device;
                connectable.connectWifi();
            }

            if(device instanceof Chargeable) {
                Chargeable chargeable = (Chargeable) device;
                chargeable.charge();
            }

            System.out.println("-------");
        }
    }
}
