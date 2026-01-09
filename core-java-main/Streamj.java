import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streamj {
    public static void main(String []args){
        List<Integer> nums = Arrays.asList(4,7,3,8,1);

        // Stream<Integer> s1 = nums.stream();
        // Stream<Integer> s2 = s1.filter(n -> n%2 == 0);
        // Stream<Integer> s3 = s2.peek(n -> System.out.println("Even number : " + n));
        // Stream<Integer> s4 = s3.map(n -> n*2);
        // int result = s4.reduce(/*default initial value*/0, (a,b) -> a+b);

        int result = nums.stream()
                        .filter(n -> n%2 == 0)
                        .peek(n -> System.out.println("Even number : " + n))
                        .map(n -> n*2)
                        .reduce(/*default initial value*/0, (a,b) -> a+b);  //adding the numbers
        System.out.println(result);
    }
}
