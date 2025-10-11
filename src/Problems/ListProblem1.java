package Problems;

//import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListProblem1 {

    /*
     * Find common int numbers from given 2 lists and add themand get sum , then add
     * the digits in the sum. then if the num is odd print it
     */
    public static void main(String[] args) {
        List<Integer> intList1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> intList2 = Arrays.asList(3, 4, 5, 6, 7);

        commonNumsFromLists(intList1, intList2);

    }

    public static void commonNumsFromLists(List<Integer> list1, List<Integer> list2) {
        int sum = 0;
        for (int num : list1) {
            if (list2.contains(num)) {
                sum = sum + num;
            }
        }

        int b = 0;
        while (sum > 0) {
            int a = sum % 10;
            b = a + b;
            sum = sum / 10;
        }
        if (b % 2 == 1) {
            System.out.println(b);
        }

    }
}
