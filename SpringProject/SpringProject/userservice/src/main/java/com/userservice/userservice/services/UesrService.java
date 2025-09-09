
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.userservice.userservice.models.User;
import com.userservice.userservice.repositories.UserRepository;
import java.util.List;

/**
 *
 * @author Mohammed
 */
@Service
public class UesrService {
    @Autowired
    private UserRepository userRepository;

    public List<User> GetAllUsers() {
        return this.userRepository.findAll();
    }

    public User GetUserById(Long id) {
        return this.userRepository.findById(id).get();
    }

    public User addUser(User user) {
        return this.userRepository.save(user);
    }
}
