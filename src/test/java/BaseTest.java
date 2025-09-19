import client.UserClient;
import generator.UserGenerator;
import io.restassured.response.ValidatableResponse;
import lombok.extern.slf4j.Slf4j;
import model.User;
import org.junit.After;
import org.junit.Before;

@Slf4j
public class BaseTest {
    public static final String ACCESS_TOKEN = "accessToken";
    protected final UserClient userClient = new UserClient();
    protected final UserGenerator userGenerator = new UserGenerator();
    protected User user;
    protected String accessToken;
    protected ValidatableResponse responseCreateUser;

    @Before
    public void createUser() {
        user = userGenerator.createUser();
        responseCreateUser = userClient.registerUser(user);
        accessToken = responseCreateUser.extract().path(ACCESS_TOKEN);
    }

    @After
    public void deleteUser() {
        if (user != null && accessToken != null) {
            userClient.deleteUser(user.toString(), accessToken);
        }
    }
}
