import java.util.HashMap;
import java.util.Map;

/**
* @author Samuel Tremblay Estable
 * something
*/


public class AddressBook {
    Map<String ,BuddyInfo> buddies;

    public AddressBook(Iterable<BuddyInfo> buddies){
        this.buddies = new HashMap<String, BuddyInfo>();

        for (BuddyInfo b: buddies){
            this.buddies.put(b.getName(), b);
        }
    }
    public AddressBook (){
        this.buddies = new HashMap<>();
    }

    public void addBuddy(BuddyInfo b){
        buddies.put(b.getName(), b);
    }
    public void removeBuddy(String name){
        buddies.remove(name);
    }

    public void listBuddies(){
        for (String name: this.buddies.keySet()){
            System.out.println(name);
        }
    }
}
