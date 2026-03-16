package dev.financeflow.dto;

import dev.financeflow.Entity.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
public class UserDto {
    private  String name;
    private  String email;
    private  String password;

    public UserDto(){}
    public UserDto(
            String name,
            String email,
            String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }


    public UserDto(User user) {
        this.name = user.getName();
        this.email = user.getEmail();
        this.password = user.getPassword();
    }

    public String name() {
        return name;
    }

    public String email() {
        return email;
    }

    public String password() {
        return password;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (UserDto) obj;
        return Objects.equals(this.name, that.name) &&
                Objects.equals(this.email, that.email) &&
                Objects.equals(this.password, that.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, email, password);
    }

    @Override
    public String toString() {
        return "UserDto[" +
                "name=" + name + ", " +
                "email=" + email + ", " +
                "password=" + password + ']';
    }


}
