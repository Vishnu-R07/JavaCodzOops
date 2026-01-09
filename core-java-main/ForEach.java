import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ForEach {
    public static void main(String []args){
        List<Integer> nums = Arrays.asList(3,4,7,1,6);

        Consumer<Integer> con = new Consumer<Integer>() {
            public void accept(Integer n) {
                System.out.println(n);
            }
        };
        nums.forEach(con);
        //nums.forEach(n -> System.out.println(n));
        // int sum = 0;
        // for(int n : nums){
        //     n = n*2;
        //     sum =sum+n;
        //     System.out.println(sum);
        // }

        // for(int n : nums) System.out.println(n);

    }
}
