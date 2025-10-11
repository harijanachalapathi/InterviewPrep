package Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReverseList {

	public static void main(String[] args) {
		ReverseList rl = new ReverseList();
		List<Integer> list1 = new ArrayList<>(Arrays.asList(10,9,5,4,2));
		rl.ReverseListOfNum(list1);
	}
	
	public void ReverseListOfNum(List<Integer> listA) {
		for(int i = listA.size()-1; i>=0; i--) {
			System.out.println(listA.get(i));
		}
	}

}
