package sales.doctor.springsecurity.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Role {

    private Integer id;

    private List<String> permissions;
}
