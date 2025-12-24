import java.util.Arrays;

class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        Arrays.sort(capacity);
        int j = 0;
        int res = 0;
        int curCap = 0;
        for(int i = capacity.length - 1; i >= 0; i--) {
            curCap += capacity[i];
            res++;
            while(curCap >= apple[j]) {
                curCap -= apple[j++];
                if(j == apple.length) {
                    return res;
                }
            }
        }
        return res;
    }
}