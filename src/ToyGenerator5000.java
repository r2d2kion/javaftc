public class ToyGenerator5000 {
    public static void main (String [] args) {
        System.out.println(" Welcome to ToyGenerator5000");
        ToyRobot krishna = new ToyRobot();
        ToyRobot arjun = new ToyRobot("Arjun","Red",15,15,"East");
        System.out.println("KRISHNA ROBOT NAME IS " + krishna.getName() + " Color is " + krishna.getColor());
        System.out.println("Arjun ROBOT NAME IS " + arjun.getName() + " Color is " + arjun.getColor());

        krishna.setName("Krishna Kamal");
        System.out.println("KRISHNA ROBOT NAME IS " + krishna.getName() + " Color is " + krishna.getColor());
        krishna.turnON();
        System.out.println("KRISHNA Power is  " + krishna.isPowerOn());
    }
}
