public class Searching
{
       //-----------------------------------------------------------------
   //  Searches the specified array of objects for the target using
   //  a binary search. Assumes the array is already sorted in
   //  ascending order when it is passed in. Returns a reference to
   //  the target object from the array if found, and null otherwise.
   //-----------------------------------------------------------------
   public static <T extends Comparable<? super T>> T binarySearch (T[] list,
                                                                    T target)
   {
      int min=0, max=list.length-1, mid=0;
      boolean found = false;
      while (!found && min <= max)
      {
         mid = min + (max - min) / 2;
         int comparison = list[mid].compareTo(target);
         if (comparison == 0)
            found = true;
         else
            if (comparison > 0)
               max = mid-1;
            else
               min = mid+1;
      }
      if (found)
         return list[mid];
      else
         return null;
   }

}