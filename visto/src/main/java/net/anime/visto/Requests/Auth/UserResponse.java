package net.anime.visto.Requests.Auth;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Base64;

@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    Long id;

    String name;

    String email;

    String password;

}
