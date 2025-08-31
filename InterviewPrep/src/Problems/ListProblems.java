package Problems;
import java.util.ArrayList;
import java.util.List;
public class ListProblems {

	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(2);
		list1.add(6);
		list1.add(4);
		List<Integer> list2 = new ArrayList<>();
		list2.add(3);
		list2.add(4);
		list2.add(5);
		list2.add(6);
		
		
		
		ListProblems lp  = new ListProblems();
		lp.commonEvenNum(list1, list2);

	}
	
	/* given two lists (List1 & List2) with some integers your task is to find
	 *  common even numbers among two lists*/
	
	public void commonEvenNum(List<Integer> list1 , List<Integer> list2){
		List<Integer> evenNum = new ArrayList<>();
		for(int i:list1) {
			if(i%2==0 && list2.contains(i)) {
				evenNum.add(i);
			}
		}
		System.out.println("Even numbers are: " + evenNum);
	}
	

}
