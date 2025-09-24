package generator;

import model.User;
import org.apache.commons.lang3.RandomStringUtils;

public class UserGenerator {

    public User createUser() {
        return new User.builder()
                .email(createUniqueEmail())
                .password(createPassword())
                .name(createName())
                .build();
                    }


    public User createUserWithNameNull() {
        return new User.builder()
                .email(createUniqueEmail())
                .password(createPassword())
                .name(null)
                .build();
    }


    public User createUserWithPasswordNull() {
        return new User.builder()
                .email(createUniqueEmail())
                .password(null)
                .name(createName())
                .build();
    }

   public User createUserWithEmailNull() {
      return new User.builder()
              .email(null)
              .password(createPassword())
              .name(createName())
              .build();
    }

    private String createUniqueEmail() {
        return String.format("%s@%s.ru", RandomStringUtils.randomAlphabetic(5),
                RandomStringUtils.randomAlphabetic(3));
    }

    private String createPassword() {
        return RandomStringUtils.randomAlphanumeric(8);
    }

    private String createName() {
        return RandomStringUtils.randomAlphabetic(6);
    }
}