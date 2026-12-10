public class PBF {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int L=1;
        int R=3;
        int sum =0;
        for(int i=1;i<=R;i++){
            sum+=arr[i];

        }
        System.out.println(sum);
    }
}
/*- Time: O(R-L+1), worst case O(n).
- Space: O(1). */