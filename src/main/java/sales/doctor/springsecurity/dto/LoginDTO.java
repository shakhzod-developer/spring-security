package sales.doctor.springsecurity.dto;

import com.sun.istack.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(exclude = "password")
@Builder
public class LoginDTO {

    @NotNull
    private String email;

    @NotNull
    private String password;
}