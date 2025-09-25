//import java.util.Scanner;
//
//public class ReverseString {
//    public static void main(String[] args) {
//        try{
//            Scanner scan = new Scanner(System.in);
//            String str = scan.nextLine();
//            String reverse = "";
//            for(int i=str.length()-1; i>=0; i--){
//                reverse = reverse + str.charAt(i);
//            }
//            System.out.println(reverse);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//}



import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        try{
            Scanner scan = new Scanner(System.in);
            String str = scan.nextLine();
            scan.close();
            StringBuilder newString = new StringBuilder(str);
            System.out.println(newString.reverse().toString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

