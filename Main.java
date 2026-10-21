public class Main 
{
    public static void main(String[] args)
    {
        Dog[] dogs = new Dog[4];
        dogs[0] = new Dog("Lily", 5);
        dogs[1] = new Dog("Jacob", 2);
        dogs[2] = new Dog("Sugar", 8);
        dogs[3] = new Dog("Bush", 3);

        for (int i = 0; i < dogs.length; i++)
        {
            System.out.println(dogs[i]);
        }
    }
}
