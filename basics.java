package ArrayList;

import java.util.* ;
//import java.util.Arraylist ;



public class basics {
	
	public static void revAL(ArrayList<Integer> list){
		for(int i = list.size()-1 ; i>=0 ; i-- ) {
			System.out.print(list.get(i)+" ");
		}
		System.out.println();
	}
	
	public static int maxAL(ArrayList<Integer> list) {
		int max = 0 ; 
		int min = Integer.MAX_VALUE;
		
		for(int i = 0 ; i<list.size(); i++) {
			if(list.get(i) > max) {
				max = list.get(i);
			}else {
				continue ;
			}
		}

		return max ;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> list = new ArrayList<>();
		
		list.add(1);//time complexity - O(1)
		list.add(3);
		list.add(2,9);
		list.add(9);
		list.add(5);
		list.add(8);
		list.add(2);
		
		int element = list.get(1); //O(1)
		
		list.remove(1); //O(n)
		list.set(1, 10); //O(N)
		list.contains(11);
		System.out.println(list +" "+ element +" "+ list.size()); 
		
//ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 3, 4, 5, 6, 7));
		revAL(list);
		System.out.println(maxAL(list));
		Collections.sort(list);
		System.out.println(list);//ascending order
		Collections.sort(list,Collections.reverseOrder());//descending order
		System.out.println(list);
	}

}
