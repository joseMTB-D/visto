package net.anime.visto.Service.Auth.Impl;

import net.anime.visto.Models.Service.Auth.User;
import net.anime.visto.Repositories.UserRepository;
import net.anime.visto.Service.Auth.Interfaces.CredentialsService;
import net.anime.visto.DTO.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CredentialsServiceImpl implements CredentialsService {

    Logger log = LoggerFactory.getLogger(CredentialsServiceImpl.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public CredentialsServiceImpl(PasswordEncoder cryptoPasswordEncoder, UserRepository userRepository) {
        this.passwordEncoder = cryptoPasswordEncoder;
        this.userRepository = userRepository;
    }


    /***
     * Registers a new user with the provided username, email, and password.
     * @param userName
     * @param email
     * @param password
     * @return
     */
    @Override
    public Response register(String userName, String email, String password) {
        log.info("[CredentialsServiceImpl-register]: Registering user: " + userName);
        Response responseDTO = new Response();
        try {
            if (userRepository.existsById(userName)) {
                responseDTO.status = "error";
                responseDTO.errorCode = 409;
                responseDTO.message = "User already exists";
                log.error("[CredentialsServiceImpl-register]: User already exists");
            } else {
                Map<Object, Object> ValidationResult = creationPasswordControl(password);
                Boolean isValidPassword = (Boolean) ((Map<?, ?>) ValidationResult.get("validation")).get("valid");
                String validationMessage = (String) ((Map<?, ?>) ValidationResult.get("message")).get("message");
                if (!isValidPassword) {
                    responseDTO.status = "error";
                    responseDTO.errorCode = 400;
                    responseDTO.message = validationMessage;
                    log.error("[CredentialsServiceImpl-register]: Invalid password -> " + validationMessage);
                    return responseDTO;
                }
                String encodedPassword = passwordEncoder.encode(password);
                User newUser = new User(userName, email, encodedPassword);
                userRepository.save(newUser);
                responseDTO.status = "success";
                responseDTO.errorCode = 201;
                responseDTO.message = "User registered successfully";
                log.info("[CredentialsServiceImpl-register]: User registered successfully");
            }
        } catch (Exception e) {
            responseDTO.status = "error";
            responseDTO.errorCode = 500;
            responseDTO.message = "Internal server error";
            log.error("[CredentialsServiceImpl-register]: Error during registration - " + e);
        }
        return responseDTO;
    }

    //TODO Mejorar el MAP para hacerlo mas claro y que devuelva un objeto con el mensaje y el booleano de validación
    /***
     * Validates the provided password against the defined password policy.
     * @param password
     * @return
     */
    private Map<Object, Object> creationPasswordControl(String password) {
        Map<String, Boolean> validationMap = new HashMap<>();
        Map<String, String> messageMap = new HashMap<>();
        Map<Object, Object> result = new HashMap<>();

        validationMap.put("valid", true);
        messageMap.put("message", "Password is valid");
        result.put("validation", validationMap);
        result.put("message", messageMap);

        if (password.length() < 6) {
            validationMap.put("valid", false);
            messageMap.put("message", "Password must be at least 6 characters long");
            result.put("validation", validationMap);
            result.put("message", messageMap);
            return result;
        }
        if (!password.matches(".*[A-Z].*")) {
            validationMap.put("valid", false);
            messageMap.put("message", "Password must contain at least one uppercase letter");
            result.put("validation", validationMap);
            result.put("message", messageMap);
            return result;
        }
        if (!password.matches(".*[a-z].*")) {
            validationMap.put("valid", false);
            messageMap.put("message", "Password must contain at least one lowercase letter");
            result.put("validation", validationMap);
            result.put("message", messageMap);
            return result;
        }
        if (!password.matches(".*\\d.*")) {
            validationMap.put("valid", false);
            messageMap.put("message", "Password must contain at least one digit");
            result.put("validation", validationMap);
            result.put("message", messageMap);
            return result;
        }
        return result;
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
                    if (passwordEncoder.matches(password, user.getPassword())) {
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
