import java.util.Scanner;

public class NumberPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int original = num;
        int reversed = 0;
        while(num > 0){
            int temp = num % 10;
            reversed = reversed * 10 + temp;
            num = num / 10;
        }
        if(reversed == original){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }

//        StringBuilder newString = new StringBuilder(String.valueOf(num));
//        if(num == Integer.valueOf(newString.reverse().toString())){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not a palindrome");
//        }
        sc.close();
    }
}
