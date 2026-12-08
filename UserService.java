import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class UserService {
    private final List<User> users = new ArrayList<>();
    public List<User> getAll() { return users; }
    public User add(User u) { users.add(u); return u; }
}
