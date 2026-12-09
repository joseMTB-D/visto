package net.anime.visto.Service.Auth.Interfaces;

import net.anime.visto.DTO.Response;

public interface CredentialsService {

    Response login(String username, String password);

    Response register(String username, String email, String password);
}
