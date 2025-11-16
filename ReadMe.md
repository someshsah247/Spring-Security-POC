### How to Run Project 

### Technology used 

The project serves as a Spring Security proof of concept (POC) designed to provide a comprehensive understanding of essential security concepts. 
It focuses on implementing authentication and authorization mechanisms based on user data stored in a database. 
This setup enables practical learning about securing applications using database-backed user credentials and role-based access control.
### Open Questions

### Points to note

### Useful Urls
1. http://localhost:8080/swagger-ui.html -- Swagger UI
2. https://generate-random.org/encryption-keys -- key generator




Reference code -- 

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