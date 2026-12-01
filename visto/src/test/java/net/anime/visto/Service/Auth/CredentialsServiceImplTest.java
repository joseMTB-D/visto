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
    public void credentialsServiceLoginTest() {
        response = credentialsService.login("tobravo","123456");
        System.out.println(response.message);
        System.out.println(response.errorCode);
        System.out.println(response.status);

        assertEquals("Login error code", 200, response.errorCode);
        assertEquals("Login status", "success", response.status);
        assertEquals("Login successful", "Login successful", response.message);
    }






}
