public class Patterns {
    public static void main() {
        invertedHangingPyramid(5);
    }

    private static void hangingPyramid(int peakNumber) {
        for(int i=1; i<=2*peakNumber - 1; i++) {
            if(i<=peakNumber){
                System.out.println("*".repeat(i));
            }
            else {
                System.out.println("*".repeat(2*peakNumber - i));
            }
        }
    }

    private static void invertedHangingPyramid(int peakCount) {
        for(int i=1; i<=2*peakCount - 1; i++) {
            if (i<=peakCount) {
                System.out.println(" ".repeat(peakCount - i) + "*".repeat(i));
            } else{
                System.out.println(" ".repeat(i - peakCount) + "*".repeat(2*peakCount - i));
            }
        }
    }
}
// i = 2 peak - 1 -> i - peak = peak - 1