public class ToyGenerator5000 {
    public static void main (String [] args) {
        System.out.println(" Welcome to ToyGenerator5000");
        ToyRobot krishna = new ToyRobot();
        ToyRobot arjun = new ToyRobot("Arjun","Red");
        System.out.println("KRISHNA ROBOT NAME IS " + krishna.name + " Color is " + krishna.color);
        System.out.println("Arjun ROBOT NAME IS " + arjun.name + " Color is " + arjun.color);
    }
}
