//import java.util.Scanner;
//
//public class SecondLargest {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int arr[] = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        int largest = Integer.MIN_VALUE;
//        int secondLargest = Integer.MIN_VALUE;
//        for(int a : arr){
//            if(a>largest){
//                secondLargest = largest;
//                largest=a;
//            } else if (a!=largest && a<largest  && a>secondLargest) {
//                secondLargest =  a;
//            }
//        }
//        if(secondLargest == Integer.MIN_VALUE){
//            System.out.println("Second Largest number is "+secondLargest);
//        }else{
//            System.out.println("No second largest number");
//        }
//    }
//}



import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int a : arr) {
            if (a > largest) {
                secondLargest = largest;
                largest = a;
            } else if (a > secondLargest && a < largest) {
                secondLargest = a;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest number");
        } else {
            System.out.println("Second largest number is " + secondLargest);
        }

        sc.close();
    }
}
