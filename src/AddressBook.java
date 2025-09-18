import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddressBook {
    Map<String ,BuddyInfo> buddies;

    public AddressBook(List<BuddyInfo> buddies){
        this.buddies = new HashMap<String, BuddyInfo>();

        for (BuddyInfo b: buddies){
            this.buddies.put(b.getName(), b);
        }
    }

    public void addBuddy(BuddyInfo b){
        buddies.put(b.getName(), b);
    }
    public void removeBuddy(String name){
        buddies.remove(name);
    }
}
