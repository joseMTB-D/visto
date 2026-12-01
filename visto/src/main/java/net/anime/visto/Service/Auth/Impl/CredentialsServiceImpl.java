package net.anime.visto.Service.Auth.Impl;

import net.anime.visto.Models.Service.Auth.User;
import net.anime.visto.Repositories.UserRepository;
import net.anime.visto.Service.Auth.Interfaces.CredentialsService;
import net.anime.visto.DTO.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CredentialsServiceImpl implements CredentialsService {

    Logger log = LoggerFactory.getLogger(CredentialsServiceImpl.class);

    private final UserRepository userRepository;

    public CredentialsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    /**
     * Validates the provided username and password against the stored credentials in the UserRepository.
     * @param userName
     * @param password
     * @return
     */
    @Override
    public Response login(String userName, String password) {
        log.info("[CredentialsServiceImpl-login]: Validating credentials for user: " + userName);
        Response responseDTO = new Response();
        boolean isValid = false;
        if(validateuser(userName,password)){
            isValid = true;
            responseDTO.status = "success";
            responseDTO.errorCode = 200;
            responseDTO.message = "Login successful";
            log.info("[CredentialsServiceImpl-login]: User validated successfully");
        }else{
            responseDTO.status = "error";
            responseDTO.errorCode = 401;
            responseDTO.message = "Invalid credentials";
            log.error("[CredentialsServiceImpl-login]: User not found");
        }

        return responseDTO;
    }

    /**
     * Validates the username by checking if it exists in the UserRepository.
     * @param userName
     * @return
     */
    private boolean validateuser(String userName,String password) {
        boolean correctUserName = false;
        boolean correctPassword = false;
        try{
            Optional<User> Users = userRepository.findById(userName);
            if(Users.isPresent()) {
                User user = Users.get();
                if (user.getUserName() != null || !user.getUserName().isEmpty() && user.getUserName().equals(userName)) {
                    correctUserName = true;
                } else {
                    log.error("[CredentialsServiceImpl-validateuserName]: User not found");
                }
                if (user.getPassword() != null || !user.getPassword().isEmpty()) {
                    String storedPasswordDecoded = user.desencriptPassword();
                    if (storedPasswordDecoded.equals(password)) {
                        correctPassword = true;
                    } else {
                        log.error("[CredentialsServiceImpl-validateuserName]: Incorrect Password");
                    }
                } else {
                    log.error("[CredentialsServiceImpl-validateuserName]: Incorrect Password");
                }
            }else{
                log.error("[CredentialsServiceImpl-validateuserName]: User not found");
                return false;
            }

            if(correctUserName && correctPassword){
                return true;
            }
        }catch(Exception e){
            //TODO Mejorar para devolver un mensaje de error
            log.error("[CredentialsServiceImpl-validateuserName]: Error during UserName validation - "+ e);
            return false;
        }
        return false;
    }
}
