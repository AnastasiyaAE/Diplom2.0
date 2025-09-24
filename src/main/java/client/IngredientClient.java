package client;

import io.restassured.response.Response;

public class IngredientClient extends Client {
    private static final String ROOT = "/ingredients";

    public Response getAllIngredients() {
        return specification()
                .get(ROOT);
    }
}