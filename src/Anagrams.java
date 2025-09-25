import java.util.Arrays;
import java.util.Scanner;

public class Anagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String first = sc.nextLine().trim().toLowerCase();
        String second = sc.nextLine().trim().toLowerCase();
        sc.close();

        char[] firstArray = first.replace(" ", "").toCharArray();
        char[] secondArray = second.replace(" ", "").toCharArray();

        Arrays.sort(firstArray);
        Arrays.sort(secondArray);

        if (Arrays.equals(firstArray, secondArray)) {
            System.out.println("Anagram");
        }else{
            System.out.println("Not an Anagram..");
        }
    }
}
