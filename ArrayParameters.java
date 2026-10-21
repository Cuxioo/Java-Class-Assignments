public class ArrayParameters 
{
    public static void switchValues(int[] first, int[] second)
    {
        for (int i = 0; i < first.length; i++)
        {
            int temporary = first[i];
            first[i] = second[i];
            second[i] = temporary;
        }
    }

    public static void main(String[] args)
    {
        int[] first = {1, 2, 3, 4};
        int[] second = {5, 6, 7, 8};

        switchValues(first, second);

        System.out.print("First array: ");
        for (int i = 0; i < first.length; i++)
        {
            System.out.print(first[i] + " ");
        }

        System.out.print("\nSecond array: ");
        for (int i = 0; i < second.length; i++)
        {
            System.out.print(second[i] + " ");
        }
        System.out.println();
    }
}
