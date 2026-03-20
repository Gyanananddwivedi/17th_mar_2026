public class EvenOddCount {
    public static void main(String[] args) {
        int[] arr = {10,15,20,30,35,40};
        int evenCount = 0;
        int oddCount = 0;

        for (int number : arr) {
            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);
    }
}