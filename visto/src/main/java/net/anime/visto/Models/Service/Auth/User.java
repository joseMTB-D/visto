package net.anime.visto.Models.Service.Auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Base64;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @Column(name = "USERNAME")
    String userName;

    String email;

    String password;

    public String encriptPassword (){
        String base64Password = Base64.getEncoder().encodeToString(this.password.getBytes());
        return base64Password;
    }

    public String desencriptPassword (){
        String base64Password = new String(Base64.getDecoder().decode(this.password));
        return base64Password;
    }
}
