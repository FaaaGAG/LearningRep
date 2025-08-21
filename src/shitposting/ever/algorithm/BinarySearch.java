package shitposting.ever.algorithm;

public class BinarySearch {
    public static void main(String[] args) {
        int[] array = {1,4,7,9,11,12,13};
        System.out.println("index: " + search(array, 11) + ", value: " + array[search(array, 11)] );

    }
    public static int binarySearch(int [] array, int item){
        int low = 0;
        int high = array.length - 1;
        int guess = 0;
        while (low <= high){
            int mid = (low + high)/2;
            guess = array[mid];
            if(guess < item){
                low = mid + 1;
            } else if (guess > item){
                high = mid -1;
            } else if (guess == item){
                return mid;
            }
        }
        return 0;
    }
    public static int search (int[] array, int element){
        int max = array.length - 1;
        int min = 0;

        while (min <= max){
            int mid = (max+min)/2;
            int temp = array[mid];
            if(temp < element){
                min = mid + 1;
            } else if (temp > element){
                max = mid - 1;
            } else return mid;
        }

        return -1;
    }
}
