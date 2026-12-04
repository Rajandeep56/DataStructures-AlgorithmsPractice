
// LC 11
public class maxArea {
   
    public static void main(String[] args) {

        int[] nums = {1, 8, 6, 2, 5, 4, 8, 3, 7};

    
        int ans = maxArea(nums);
        System.out.println(ans);
    //     for (int i = 0; i < ans.length; i++) {
    //         System.out.println(ans[i][0] + "-" + ans[i][1]);
    //     }
    // }
}


        public static int maxArea(int[] height) {
            /*
            You are given an integer array height of length n. 
            There are n vertical lines drawn such that the two 
            endpoints of the ith line are (i, 0) and (i, height[i]).
            Find two lines that together with the x-axis form a container, 
            such that the container contains the most water.
            Return the maximum amount of water a container can store.
            Notice that you may not slant the container.

            int[] height = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
            int[] height = new int[]{1, 1};
            given: an array
            return int maxarea max len * max breadth
            manually : {1*8-0=8:8; 7*8-1=49:49; 3*7-1=18; 8*6-1=40; 6*6-2=24;2*6-3=6; 5*6-4=10;4*1=5 }
            brute force: -- maybe 2 arrays one from left keeping track max so far and from right max so far and finding the readth which makes highest area;
            repeating : max min 
            optimization :  2pointers move the pointer with smaller height inwards. keep the max updated 
            */
           int left = 0; int right = height.length-1;
           int max = 0;
           while(left < right){
                int len = Math.min(height[left], height[right]);
                int breadth = right-left;
                max = Math.max(max, len * breadth);
                if(height[left]<height[right])
                {
                    left++;
                } else {
                    right--;
                }
           }
            return max;
        }
}
