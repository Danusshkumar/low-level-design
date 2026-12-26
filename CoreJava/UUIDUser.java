import java.util.UUID;

public class UUIDUser {
    public static void main(String[] args){
        UUID uuid = UUID.randomUUID();
        System.out.println(uuid.toString());
    }
}
