package models;


import java.util.Optional;
import enums.TableStatus;

public class Table {
    private String tableId;
    private TableStatus tableStatus;
    private Optional<User> currentUser;

    public Table(String tableId){
        this.tableId = tableId;
        this.tableStatus = TableStatus.AVAILABLE;
    }

    public String getId(){
        return this.tableId;
    }

    public void setCurrentUser(User user){
        this.currentUser = Optional.of(user);
    }
}