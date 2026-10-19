public class ArrayTasks
{
    public static void main(String[] args)
    {
        String[] names = {"Abby", "Ben", "Chris", "Diana", "Evan"};

        System.out.println("Names:");
        for (String name : names)
        {
            System.out.println(name);
        }

        String smallest = names[0];
        for (int i = 1; i < names.length; i++)
        {
            if (names[i].compareTo(smallest) < 0)
            {
                smallest = names[i];
            }
        }

        System.out.println("Smallest name: " + smallest);
    }
}
