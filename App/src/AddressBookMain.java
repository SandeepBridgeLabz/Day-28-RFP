import java.util.*;
import java.util.stream.Collectors;

class Contact {
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phoneNumber;
    private String email;

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String zip,
                   String phoneNumber, String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getZip() { return zip; }

    public void setAddress(String address) { this.address = address; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
    public void setZip(String zip) { this.zip = zip; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Contact)) return false;

        Contact contact = (Contact) obj;

        return firstName.equalsIgnoreCase(contact.firstName)
                && lastName.equalsIgnoreCase(contact.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName.toLowerCase(), lastName.toLowerCase());
    }

    @Override
    public String toString() {
        return "\nFirst Name : " + firstName +
                "\nLast Name  : " + lastName +
                "\nAddress    : " + address +
                "\nCity       : " + city +
                "\nState      : " + state +
                "\nZip        : " + zip +
                "\nPhone      : " + phoneNumber +
                "\nEmail      : " + email +
                "\n--------------------------------";
    }
}

class AddressBook {

    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {

        boolean exists = contacts.stream()
                .anyMatch(c ->
                        c.getFirstName().equalsIgnoreCase(contact.getFirstName())
                                && c.getLastName().equalsIgnoreCase(contact.getLastName()));

        if (exists) {
            System.out.println("Duplicate Contact Not Allowed!");
            return;
        }

        contacts.add(contact);
        System.out.println("Contact Added Successfully.");
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No Contacts Available.");
            return;
        }
        contacts.forEach(System.out::println);
    }

    public void editContact(String firstName, Scanner sc) {

        for (Contact contact : contacts) {

            if (contact.getFirstName().equalsIgnoreCase(firstName)) {

                System.out.print("New Address: ");
                contact.setAddress(sc.nextLine());

                System.out.print("New City: ");
                contact.setCity(sc.nextLine());

                System.out.print("New State: ");
                contact.setState(sc.nextLine());

                System.out.print("New Zip: ");
                contact.setZip(sc.nextLine());

                System.out.print("New Phone: ");
                contact.setPhoneNumber(sc.nextLine());

                System.out.print("New Email: ");
                contact.setEmail(sc.nextLine());

                System.out.println("Contact Updated.");
                return;
            }
        }

        System.out.println("Contact Not Found.");
    }

    public void deleteContact(String firstName) {

        boolean removed = contacts.removeIf(
                contact -> contact.getFirstName()
                        .equalsIgnoreCase(firstName));

        if (removed)
            System.out.println("Contact Deleted.");
        else
            System.out.println("Contact Not Found.");
    }

    public void searchByCity(String city) {

        contacts.stream()
                .filter(c -> c.getCity().equalsIgnoreCase(city))
                .forEach(System.out::println);
    }

    public void searchByState(String state) {

        contacts.stream()
                .filter(c -> c.getState().equalsIgnoreCase(state))
                .forEach(System.out::println);
    }

    public void countByCity() {

        Map<String, Long> cityCount =
                contacts.stream()
                        .collect(Collectors.groupingBy(
                                Contact::getCity,
                                Collectors.counting()));

        System.out.println(cityCount);
    }

    public void countByState() {

        Map<String, Long> stateCount =
                contacts.stream()
                        .collect(Collectors.groupingBy(
                                Contact::getState,
                                Collectors.counting()));

        System.out.println(stateCount);
    }

    public void sortByName() {

        contacts.stream()
                .sorted(Comparator.comparing(Contact::getFirstName))
                .forEach(System.out::println);
    }

    public void sortByCity() {

        contacts.stream()
                .sorted(Comparator.comparing(Contact::getCity))
                .forEach(System.out::println);
    }

    public void sortByState() {

        contacts.stream()
                .sorted(Comparator.comparing(Contact::getState))
                .forEach(System.out::println);
    }

    public void sortByZip() {

        contacts.stream()
                .sorted(Comparator.comparing(Contact::getZip))
                .forEach(System.out::println);
    }
}

public class AddressBookMain {

    static Scanner sc = new Scanner(System.in);

    static Contact createContact() {

        System.out.print("First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.print("City: ");
        String city = sc.nextLine();

        System.out.print("State: ");
        String state = sc.nextLine();

        System.out.print("Zip: ");
        String zip = sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        return new Contact(firstName, lastName,
                address, city, state, zip,
                phone, email);
    }

    public static void main(String[] args) {

        System.out.println("Welcome To Address Book Program");

        Map<String, AddressBook> addressBooks =
                new HashMap<>();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Create Address Book");
            System.out.println("2. Add Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. Search By City");
            System.out.println("7. Search By State");
            System.out.println("8. Count By City");
            System.out.println("9. Count By State");
            System.out.println("10. Sort By Name");
            System.out.println("11. Sort By City");
            System.out.println("12. Sort By State");
            System.out.println("13. Sort By Zip");
            System.out.println("14. Exit");

            System.out.print("Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 14) {
                System.out.println("Thank You!");
                break;
            }

            System.out.print("Address Book Name: ");
            String bookName = sc.nextLine();

            addressBooks.putIfAbsent(bookName, new AddressBook());

            AddressBook book = addressBooks.get(bookName);

            switch (choice) {

                case 1:
                    System.out.println("Address Book Created.");
                    break;

                case 2:
                    book.addContact(createContact());
                    break;

                case 3:
                    System.out.print("Enter First Name: ");
                    book.editContact(sc.nextLine(), sc);
                    break;

                case 4:
                    System.out.print("Enter First Name: ");
                    book.deleteContact(sc.nextLine());
                    break;

                case 5:
                    book.displayContacts();
                    break;

                case 6:
                    System.out.print("Enter City: ");
                    book.searchByCity(sc.nextLine());
                    break;

                case 7:
                    System.out.print("Enter State: ");
                    book.searchByState(sc.nextLine());
                    break;

                case 8:
                    book.countByCity();
                    break;

                case 9:
                    book.countByState();
                    break;

                case 10:
                    book.sortByName();
                    break;

                case 11:
                    book.sortByCity();
                    break;

                case 12:
                    book.sortByState();
                    break;

                case 13:
                    book.sortByZip();
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}