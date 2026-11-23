
public class Sorting {
	
	public static <T extends Comparable<? super T>> void selectionSort(T[] list)
	{
		int min;
		T temp;
		for(int index = 0; index < list.length-1; index++)
		{
			min = index;
			for(int scan = index+1; scan < list.length;scan++)
			{
				if(list[scan].compareTo(list[min]) < 0)
					min = scan;				
			}
			
			temp = list[index];
			list[index] = list[min];
			list[min] = temp;			
			
		}
	}

}
