import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // This method should interact with the database to fetch user details
        // For simplicity, throwing an exception. In real scenario, you should fetch user details from database.
        throw new UsernameNotFoundException("User not found with username: " + username);
    }
}