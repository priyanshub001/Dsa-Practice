/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // int left = 1;
        // int right = n;

        // while (left < right) {

        //     int mid = left + (right - left) / 2;

        //     if (isBadVersion(mid)) {

        //         right = mid;

        //     } else {

        //         left = mid + 1;
        //     }
        // }

        // return left;


        int s = 1;
        int e = n;

        int ans = n;

        while(s<=e){

            int mid = s+(e-s) /2;

            if(isBadVersion(mid)){
                ans = mid;
                e = mid-1;

            }else{
                s = mid+1;
            }
        }

        return ans;

          
    }
}