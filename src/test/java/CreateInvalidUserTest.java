import client.UserClient;
import generator.UserGenerator;
import io.restassured.response.ValidatableResponse;
import lombok.extern.slf4j.Slf4j;
import model.UserWithoutEmail;
import model.UserWithoutName;
import model.UserWithoutPassword;
import org.apache.http.HttpStatus;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;

@Slf4j
public class CreateInvalidUserTest {
    public static final String SUCCESS = "success";
    public static final String MESSAGE = "message";
    public static final String TEXT_MESSAGE_REQUIRED_FIELDS = "Email, password and name are required fields";
    private final UserClient userClient = new UserClient();
    private final UserGenerator userGenerator = new UserGenerator();

    @Test
    public void registerUserWithoutName() {
        UserWithoutName userWithoutName = userGenerator.createUserWithoutName();

        ValidatableResponse response = userClient.registerUser(userWithoutName); // Использовать registerUser

        response.statusCode(HttpStatus.SC_FORBIDDEN)
                .and().body(SUCCESS, equalTo(false))
                .and().body(MESSAGE, equalTo(TEXT_MESSAGE_REQUIRED_FIELDS));
    }

    @Test
    public void registerUserWithNameNull() {
        UserWithoutName user = userGenerator.createUserWithNameNull();

        ValidatableResponse response = userClient.registerUser(user); // Использовать registerUser

        response.statusCode(HttpStatus.SC_FORBIDDEN)
                .and().body(SUCCESS, equalTo(false))
                .and().body(MESSAGE, equalTo(TEXT_MESSAGE_REQUIRED_FIELDS));
    }

    @Test
    public void registerUserWithoutPassword() {
        UserWithoutPassword userWithoutPassword = userGenerator.createUserWithoutPassword();

        ValidatableResponse response = userClient.registerUser(userWithoutPassword); // Использовать registerUser

        response.statusCode(HttpStatus.SC_FORBIDDEN)
                .and().body(SUCCESS, equalTo(false))
                .and().body(MESSAGE, equalTo(TEXT_MESSAGE_REQUIRED_FIELDS));
    }

    @Test
    public void registerUserWithPasswordNull() {
        UserWithoutPassword user = userGenerator.createUserWithPasswordNull();

        ValidatableResponse response = userClient.registerUser(user); // Использовать registerUser

        response.statusCode(HttpStatus.SC_FORBIDDEN)
                .and().body(SUCCESS, equalTo(false))
                .and().body(MESSAGE, equalTo(TEXT_MESSAGE_REQUIRED_FIELDS));
    }

    @Test
    public void registerUserWithoutEmail() {
        UserWithoutEmail userWithoutEmail = userGenerator.createUserWithoutEmail();

        ValidatableResponse response = userClient.registerUser(userWithoutEmail); // Использовать registerUser

        response.statusCode(HttpStatus.SC_FORBIDDEN)
                .and().body(SUCCESS, equalTo(false))
                .and().body(MESSAGE, equalTo(TEXT_MESSAGE_REQUIRED_FIELDS));
    }

    @Test
    public void registerUserWithEmailNull() {
        UserWithoutEmail user = userGenerator.createUserWithEmailNull();

        ValidatableResponse response = userClient.registerUser(user); // Использовать registerUser

        response.statusCode(HttpStatus.SC_FORBIDDEN)
                .and().body(SUCCESS, equalTo(false))
                .and().body(MESSAGE, equalTo(TEXT_MESSAGE_REQUIRED_FIELDS));
    }
}