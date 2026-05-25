import java.util.Scanner;

public class Palindrome1 {
    public static void main(String args[]) {
        System.out.println("Enter a String:");
        try (Scanner sc = new Scanner(System.in)) {
            String str = sc.nextLine();
        String rev =  "";
        for(int i=str.length()-1;i>=0;i--) {
             rev = rev + str.charAt(i);
        }
        if(str.equals(rev)) {
            System.out.println("it is palindrome");
        }
        else {
            System.out.println("Not a aplindrome");
        }
        }
    }
    
}


