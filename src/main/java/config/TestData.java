package config;

import lombok.Getter;

@Getter
public class TestData {
    public static final String BASE_URL = "https://stellarburgers.nomoreparties.site";
    public static final String API_URL = "https://stellarburgers.nomoreparties.site/api/auth";

    public static final String TEST_USER_EMAIL = "testuser" + System.currentTimeMillis() + "@yandex.ru";
    public static final String TEST_USER_PASSWORD = "password123";
    public static final String SHORT_PASSWORD = "123";
}