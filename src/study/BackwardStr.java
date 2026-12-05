package study;

public class BackwardStr {
    public static void main(String[] args) {
//        System.out.println("Welcome to Backward ");
//        String name = "Kamal";
//        String backwards = "";
//        System.out.println("Name is " + name);
//        int namelen = name.length();
//        for(int i = namelen-1 ; i >= 0 ; i--){
//            backwards = backwards + name.substring(i,i+1);
//        }
//
//        System.out.println("Backward Name is " + backwards);
//        boolean result = (10 / 2 == 2) || (5 > 3) ;
//        System.out.println(result);
//
//        int count = 0;
//        for (int i = 1; i < 5 ; i++) {
//            count++;
//        }
//        System.out.println("count "+ count);
//        for (int i = 0; i < 4; i++) {
//            for (int j = 0; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println("");
//        }

//        int x = 0;
//        int y = 10;
//        if (x == 0 && (y / x > 1)) {
//            System.out.println("Result A");
//        } else {
//            System.out.println("Result B");
//        }

        int count = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {
                System.out.print ("*");
            }
            System.out.println ();

        }
        System.out.println(432 % 10);
    }
}
