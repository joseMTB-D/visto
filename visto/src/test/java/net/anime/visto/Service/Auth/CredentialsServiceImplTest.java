package net.anime.visto.Service.Auth;

import net.anime.visto.DTO.Response;
import net.anime.visto.Service.Auth.Interfaces.CredentialsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.springframework.test.util.AssertionErrors.assertEquals;

@SpringBootTest
public class CredentialsServiceImplTest {

    @Autowired
    private CredentialsService credentialsService;

    private Response response;



    @Test
    public void credentialsServiceRegisterOKTest() {
        response = credentialsService.register("tobravo_1", "tobravo_1@example.com", "Alpha123");
        System.out.println(response.message);
        System.out.println(response.errorCode);
        System.out.println(response.status);

        assertEquals("Register error code", 201, response.errorCode);
        assertEquals("Register status", "success", response.status);
        assertEquals("Register successful", "User registered successfully", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKOLowercaseTest() {
        response = credentialsService.register("tobravo_2", "tobravo_2@example.com", "ALPHA123");
        System.out.println(response.message);
        System.out.println(response.errorCode);
        System.out.println(response.status);

        assertEquals("Register error code", 400, response.errorCode);
        assertEquals("Register status", "error", response.status);
        assertEquals("Register successful", "Password must contain at least one lowercase letter", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKOUppercaseTest() {
        response = credentialsService.register("tobravo_3", "tobravo_3@example.com", "alpha123");
        System.out.println(response.message);
        System.out.println(response.errorCode);
        System.out.println(response.status);

        assertEquals("Register error code", 400, response.errorCode);
        assertEquals("Register status", "error", response.status);
        assertEquals("Password must contain at least one uppercase letter", "Password must contain at least one uppercase letter", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKONoDigitsTest() {
        response = credentialsService.register("tobravo_4", "tobravo_4@example.com", "AlphaBeta");
        System.out.println(response.message);
        System.out.println(response.errorCode);
        System.out.println(response.status);

        assertEquals("Register error code", 400, response.errorCode);
        assertEquals("Register status", "error", response.status);
        assertEquals("Password must contain at least one digit", "Password must contain at least one digit", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKOBadSizeTest() {
        response = credentialsService.register("tobravo_5", "tobravo_5@example.com", "Alph1");
        System.out.println(response.message);
        System.out.println(response.errorCode);
        System.out.println(response.status);

        assertEquals("Register error code", 400, response.errorCode);
        assertEquals("Register status", "error", response.status);
        assertEquals("Password must be at least 6 characters long", "Password must be at least 6 characters long", response.message);
    }






}
