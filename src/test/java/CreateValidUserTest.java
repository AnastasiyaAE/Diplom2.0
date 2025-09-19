import generator.UserGenerator;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.Assert.assertNotNull;

@Slf4j
public class CreateValidUserTest extends BaseTest {
    public static final String SUCCESS = "success";
    public static final String MESSAGE = "message";
    public static final String TEXT_MESSAGE_EXISTS = "User already exists";
    private final UserGenerator userGenerator = new UserGenerator();

    @Test
    @DisplayName("Регистрация валидного пользователя")
    public void registerUniqueUser() {
        user = userGenerator.createUser();
        log.info("Попытка создания пользователя: {}", user);

        ValidatableResponse response = userClient.registerUser(user);
        log.info("Получен ответ от сервера: {}", response.extract().body().asString());
        accessToken = response.extract().path("accessToken");
        assertNotNull("accessToken не должен быть null", accessToken);

        response.assertThat()
                .statusCode(HttpStatus.SC_OK)
                .and().body(SUCCESS, equalTo(true));
    }

    @Test
    @DisplayName("Повторная регистрация уже имеющегося пользователя")
    public void registerUserWithExistingEmail() {
        user = userGenerator.createUser();
        ValidatableResponse response = userClient.registerUser(user);
        accessToken = response.extract().path("accessToken");
        assertNotNull("accessToken не должен быть null", accessToken);
        response.assertThat() // Используем assertThat() для проверок
                .statusCode(HttpStatus.SC_OK)
                .and().body(SUCCESS, equalTo(true));

        ValidatableResponse badResponse = userClient.registerUser(user);
        log.info("Попытка создания существующего пользователя: {}", user);
        log.info("Получен ответ от сервера: {}", badResponse.extract().body().asString());

        badResponse.assertThat()
                .statusCode(HttpStatus.SC_FORBIDDEN)
                .and().body(SUCCESS, equalTo(false))
                .and().body(MESSAGE, equalTo(TEXT_MESSAGE_EXISTS));
    }
}