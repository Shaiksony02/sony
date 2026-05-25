public class Long {
    public static void main(String[] args) {
        int lightspeed;
        long days,seconds,distance;
        lightspeed = 30000;
        days = 1000;
        seconds = days * 24 * 60 * 60;
        distance = lightspeed * seconds;
        System.out.println("\n in " + days);
        System.out.println("days light will travel about");
        System.out.println(distance +" miles");
    }
}
