import java.util.Arrays;
public class ClothesonaRope {
    public static int maxClothes(int[] A, int L) {
        Arrays.sort(A);
        int totalLength = 0;
        int count = 0;
        for (int i = 0; i < A.length; i++) {
            if (totalLength + A[i] <= L) {
                totalLength += A[i];
                count++;
            } else {
                break;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int L = 10;
        int[] A = {4, 2, 7, 1, 3};
        int answer = maxClothes(A, L);
        System.out.println(answer);
    }
}