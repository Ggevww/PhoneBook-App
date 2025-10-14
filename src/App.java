import java.util.*;

public class App {
    private static boolean numberChecker(String phoneNumber) {
        return phoneNumber.matches("\\d{9}");
    }
    public static void main(String[] args) {
        int selection;
        Scanner input = new Scanner(System.in);
        Map<String, List<String>> phoneBook = new TreeMap<>();
        while(true){
            System.out.println("Choose from these choices");
            System.out.println("-------------------------\n");
            System.out.println("1) Add 2)Delete 3)Search 4)List All 5)Exit ");

            selection = input.nextInt();
            input.nextLine();
            switch (selection) {
                case 1->{
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("Phone Number: ");
                    String phoneNumber = input.nextLine();
                    if (numberChecker(phoneNumber)) {
                        phoneBook.putIfAbsent(name, new ArrayList<>()); // make sure the contact exists

                        List<String> numbers = phoneBook.get(name); // get the contact’s number list

                        if (numbers.contains(phoneNumber)) {
                            System.out.println("This number already exists for this contact.");
                        } else {
                            numbers.add(phoneNumber);
                            System.out.println("Contact added successfully.");
                        }
                    } else {
                        System.out.println("Invalid phone number format. It must be 9 digits.");
                    }

                }

                case 2 ->{
                    System.out.print("Name to delete: ");
                    String nameToDelete = input.nextLine();
                    if (phoneBook.containsKey(nameToDelete)) {
                        phoneBook.remove(nameToDelete);
                        System.out.println("Contact deleted successfully.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                }

                case 3->{
                    System.out.print("Name to search: ");
                    String nameToSearch = input.nextLine();
                    if (phoneBook.containsKey(nameToSearch)) {
                        System.out.println("Phone Numbers: " + phoneBook.get(nameToSearch));
                    } else {
                        System.out.println("Contact not found.");
                    }
                }

                case 4->{
                    if (phoneBook.isEmpty()) {
                        System.out.println("Phone book is empty.");
                    } else {
                        System.out.println("All Contacts:");
                        for (Map.Entry<String, List<String>> entry : phoneBook.entrySet()) {
                            System.out.println(entry.getKey() + ": " + entry.getValue());
                        }
                    }
                }
                case 5->{
                    System.out.println("Exiting the program.");
                    input.close();
                    return;

                }
                default -> System.out.println("Invalid choice. Please try again.");
            }

        }



    }

}
