public class main {
    public static void main(String[] args) {
        BuddyInfo bud = new BuddyInfo("Homer");
        AddressBook addressBook = new AddressBook();
        addressBook.addBuddy(bud);
        addressBook.removeBuddy("Homer");
        System.out.println("AddressBook");
    }
}
