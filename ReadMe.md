### How to Run Project 

### Technology used 

### Open Questions

### Points to note

### Useful Urls
1. http://localhost:8080/swagger-ui.html -- Swagger UI
2. https://generate-random.org/encryption-keys -- key generator



import org.springframework.security.access.prepost.PreAuthorize;

@Service
public class EmployeeService {

    @PreAuthorize("hasRole('ADMIN')")
    public void adminOnlyMethod() {
        // Only accessible by users with role ADMIN
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public void adminOrManagerMethod() {
        // Accessible by ADMIN or MANAGER
    }

    @PreAuthorize("#username == authentication.name or hasRole('ADMIN')")
    public void updateProfile(String username) {
        // Accessible by owner or ADMIN
    }
}