public class LargestNumber {
    public static void main(String[] args) {
        int arr[] = {-111,12,31,41,15,61};
        int max = 0;
        for(int a:arr){
            if(a>max){
                max = a;
            }
        }
        System.out.println(max);
    }
}
