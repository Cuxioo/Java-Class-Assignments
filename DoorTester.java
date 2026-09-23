public class DoorTester
{
    public static void main(String[] args)
    {
        Door door = new Door();

        System.out.println(door.getName());
        System.out.println(door.getState());

        door.setName("Front Door");
        door.setState("open");

        System.out.println(door.getName());
        System.out.println(door.getState());
    }
}