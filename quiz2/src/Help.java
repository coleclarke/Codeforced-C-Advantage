import java.util.Scanner;
import java.util.ArrayList;
public class Help {
    public static void compute(int i, ArrayList<Integer> arr, ArrayList<Integer> nums) {
        int spot = 0;
        String output = "";
        for(int j = 0; j < i; j++) {
            int[] k = new int[arr.get(j)];
            int[] out = new int[arr.get(j)];
            int max = 0;
            int max2 = 0;
            for(int o = 0; o < arr.get(j); o++) {
                if(o == 0){
                    max = nums.get(spot);
                    max2 = nums.get(spot);
                }
                else{
                    if(nums.get(spot) > max){
                        max2 = max;
                        max = nums.get(spot);
                    }
                    else if(nums.get(spot) > max2){
                        max2 = nums.get(spot);
                    }
                }
                k[o] = nums.get(spot);
                spot++;
            }
            for(int o = 0; o < arr.get(j); o++) {
                if(k[o] == max) {
                    out[o] = k[o] - max2;
                }else{
                    out[o] = k[o] - max;

                }
            }
            for(int l = 0; l < out.length; l++) {
                output += out[l] + " ";
            }
            output += "\n";
        }
        System.out.println(output + "Made by cole");
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter number of tests");
        int tests = s.nextInt();
        ArrayList<Integer> testNum = new ArrayList<>();
        ArrayList<Integer> ints = new ArrayList<>();

        for(int i = 0; i < tests; i++){
            System.out.println("Input length");
            testNum.add(s.nextInt());
            System.out.println("Input Integers");
            for(int l = 0; l < testNum.get(i); l++){
                ints.add(s.nextInt());
            }
        }
        compute(tests, testNum, ints);
    }
}
