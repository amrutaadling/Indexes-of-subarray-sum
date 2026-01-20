import java.util.ArrayList;

public class IndexesOfSubarraySum {
    public static ArrayList<Integer> subarrySum(int arr[], int target) {
        ArrayList<Integer> list = new ArrayList<>();
        
        int start = 0, sum = 0;
        for (int end =0; end<arr.length; end++) {
            sum += arr[end];
            
            while (sum > target) {
                sum -= arr[start];
                start++;
            }
            
            if (target == sum) {
                list.add(start+1);
                list.add(end +1);
                return list;
            }
        }
        list.add(-1);
        return list;
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 7, 5};
        int target = 12;
        System.out.println(subarrySum(arr, target));
        System.out.println(arr.length+1);
    }
}
