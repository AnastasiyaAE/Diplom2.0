import client.UserClient;
import generator.UserGenerator;
import model.User;
import org.apache.http.HttpStatus;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;

public class LoginUserTest extends BaseTest {
    public static final String SUCCESS = "success";
    public static final String INCORRECT_EMAIL = "incorrectEmail@new.ru";
    public static final String INCORRECT_PASSWORD = "incorrect_password";
    private final UserGenerator userGenerator = new UserGenerator();
    private final UserClient userClient = new UserClient();
    private User user;

    @Test
    public void loginCorrectUser() {
        userClient.loginUser(user)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .and().body(SUCCESS, equalTo(true));
    }

    @Test
    public void loginWithNameNull() {
        User userWithNameNull = userGenerator.createUserWithNameNull();

        userClient.loginUser(userWithNameNull)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .and().body(SUCCESS, equalTo(true));
    }


    @Test
    public void loginWithPasswordNull() {
        User userWithPasswordNull = userGenerator.createUserWithPasswordNull();

        userClient.loginUser(userWithPasswordNull)
                .then()
                .statusCode(HttpStatus.SC_UNAUTHORIZED)
                .and().body(SUCCESS, equalTo(false));
    }

    @Test
    public void loginWithPasswordIncorrect() {
        User userWithIncorrectPassword = User.builder()
                .email(user.getEmail())
                .password(INCORRECT_PASSWORD)
                .name(user.getName())
                .build();
        userClient.loginUser(userWithIncorrectPassword)
                .then()
                .statusCode(HttpStatus.SC_UNAUTHORIZED)
                .and().body(SUCCESS, equalTo(false));
    }



    @Test
    public void loginWithEmailNull() {
        User userWithEmailNull = userGenerator.createUserWithEmailNull();

        userClient.loginUser(userWithEmailNull)
                .then()
                .statusCode(HttpStatus.SC_UNAUTHORIZED)
                .and().body(SUCCESS, equalTo(false));
    }

    @Test
    public void loginWithEmailIncorrect() {
        User userWithIncorrectEmail = User.builder()
                .email(INCORRECT_EMAIL)
                .password(user.getPassword())
                .name(user.getName())
                .build();
        userClient.loginUser(userWithIncorrectEmail)
                .then()
                .statusCode(HttpStatus.SC_UNAUTHORIZED)
                .and().body(SUCCESS, equalTo(false));
    }
}