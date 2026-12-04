
import java.util.Arrays;
// LC 56
public class mergeIntervals {
   
    public static void main(String[] args) {

        int[][] nums = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        Solution solver = new Solution();

    
        int[][] ans = solver.merge(nums);

        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i][0] + "-" + ans[i][1]);
        }
    }
}

class Solution {

    public int[][] merge(int[][] nums) {
        Arrays.sort(nums, (a, b) ->
            Integer.compare(a[0], b[0])
        );
        int[][] ans = new int[nums.length][2];
        int start =  nums[0][0];
        int end =  nums[0][1];
        if(nums.length==1){
            return new int [][]{{start, end}};
        }

        
        int left = 0;

        for (int i = 1; i < nums.length; i++) {

            int currStart = nums[i][0];
            int currEnd = nums[i][1];

            if (end >= currStart && end <= currEnd) {
                end = currEnd;
            } else if (end <= currStart) {
                 ans[left][0] = start;
                ans[left][1] = end;
                left++;
                start = currStart;
                end = currEnd;
            } 
            ans[left][0] = start;
            ans[left][1] = end;
        }

        return Arrays.copyOf(ans, left+1);
    }
}
