import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerateHash {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String userPassword = "UserPW!";
        String managerPassword = "ManagerPW!";

        System.out.println("Hash utilisateur : "
                + encoder.encode(userPassword));

        System.out.println("Hash manager : "
                + encoder.encode(managerPassword));
    }
}