/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int first = 1;
        int last = n;
        while(first <= last) {
            int bad = first + (last - first)/2;
            if(isBadVersion(bad)) {
                last = bad - 1;
            }
            else first = bad + 1;
        }
        return first;
    }
}