package min.identityservice.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@Data
public class UserCreationRequest {
    String username;
    String fullName;
    String password;
}
