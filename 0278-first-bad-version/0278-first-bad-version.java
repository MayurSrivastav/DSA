/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=0;
        int u=n;
        int m=0;
        while(l<=u){
            m=l+(u-l)/2;
            if(isBadVersion(m)==true){
                u=m-1;
            }
            else{
                l=m+1;
            }
        }
        return l;
    }
}