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

        assertEquals("Register error code", 201, response.code);
        assertEquals("Register status", "success", response.status);
        assertEquals("Register successful", "User registered successfully", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKOLowercaseTest() {
        response = credentialsService.register("tobravo_2", "tobravo_2@example.com", "ALPHA123");

        assertEquals("Register error code", 400, response.code);
        assertEquals("Register status", "error", response.status);
        assertEquals("Invalid password:[\n" +
                " -Password must contain at least one uppercase letter.\n" +
                "]",
                "Invalid password:[\n" +
                        " -Password must contain at least one lowercase letter.\n" +
                        "]", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKOUppercaseTest() {
        response = credentialsService.register("tobravo_3", "tobravo_3@example.com", "alpha123");

        assertEquals("Register error code", 400, response.code);
        assertEquals("Register status", "error", response.status);
        assertEquals("Invalid password:[\n" +
                " -Password must contain at least one uppercase letter.\n" +
                "]",
                "Invalid password:[\n" +
                        " -Password must contain at least one uppercase letter.\n" +
                        "]", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKONoDigitsTest() {
        response = credentialsService.register("tobravo_4", "tobravo_4@example.com", "AlphaBeta");

        assertEquals("Register error code", 400, response.code);
        assertEquals("Register status", "error", response.status);
        assertEquals("Invalid password:[\n" +
                " -Password must contain at least one digit.\n" +
                "]",
                "Invalid password:[\n" +
                        " -Password must contain at least one digit.\n" +
                        "]", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKOBadSizeTest() {
        response = credentialsService.register("tobravo_5", "tobravo_5@example.com", "Alph1");


        assertEquals("Register error code", 400, response.code);
        assertEquals("Register status", "error", response.status);
        assertEquals("Invalid password:[\n" +
                " -Password must be at least 6 characters long.\n" +
                "]",
                "Invalid password:[\n" +
                        " -Password must be at least 6 characters long.\n" +
                        "]", response.message);
    }

    @Test
    public void credentialsServiceCreationPasswordControlKOMultipleErrors() {
        response = credentialsService.register("tobravo6", "tobravo_6@example.com", "a1");

        assertEquals("Register error code", 400, response.code);
        assertEquals("Register status", "error", response.status);
        assertEquals("Invalid password:[\n" +
                        " -Password must be at least 6 characters long.\n" +
                        " -Password must contain at least one uppercase letter.\n" +
                        "]",
                "Invalid password:[\n" +
                " -Password must be at least 6 characters long.\n" +
                " -Password must contain at least one uppercase letter.\n" +
                "]", response.message);
    }


    @Test
    public void credentialsServiceLoginOKTest() {
        response = credentialsService.login("tobravo_1", "Alpha123");

        assertEquals("Login error code", 200, response.code);
        assertEquals("Login status", "success", response.status);
        assertEquals("Login successful", "Login successful", response.message);
    }

    @Test
    public void credentialsServiceLoginKOTest() {
        response = credentialsService.login("tobravo_1", "Alpha13");

        assertEquals("Login error code", 401, response.code);
        assertEquals("Login status", "error", response.status);
        assertEquals("Invalid credentials", "Invalid credentials", response.message);
    }





}
