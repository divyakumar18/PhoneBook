import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private final Map<String, String> contacts = new HashMap<>();
    Scanner scanner = new Scanner(System.in);

    public void addContact(String name, String number)
    {
        contacts.put(name, number);

        System.out.println("Contact Added For "+name+" and Number is "+number);
    }

    public void addUserContact()
    {
        System.out.print("Enter name : ");
        String name = scanner.next();

        System.out.print("Enter number : ");
        String number = scanner.next();

        contacts.put(name, number);

        System.out.println("Contact Added For "+name+" and Number is "+number);
    }

    public void searchContact(String name)
    {
        if (!contacts.isEmpty() && contacts.containsKey(name))
        {
            System.out.println("Contact found : " + name + " " + contacts.get(name));
        }
        else
        {
            System.out.println("Contact not found");
        }
    }

    public void deleteContact(String name)
    {
        if (!contacts.isEmpty() && contacts.containsKey(name)){
            System.out.println("Deleted "+ name + " " +contacts.remove(name));
        }
    }

    public void displayAllContacts()
    {
        if (contacts.isEmpty())
        {
            System.out.println("Phonebook is empty.");
        }
        else{
            for(Map.Entry<String, String> e : contacts.entrySet())
            {
                System.out.println(e.getKey() + " : " + e.getValue());
            }
        }
    }


    public static void main(String[] args) {
        Main pb = new Main();
        pb.addContact("Alice", "9876543210");
        pb.addContact("Bob", "1234567890");
        pb.addUserContact();
        pb.addUserContact();
        pb.displayAllContacts();
        pb.searchContact("Alice");
        pb.deleteContact("Bob");
        pb.displayAllContacts();
    }
}