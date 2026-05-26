package controllers;

import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

public class UsersController {

    public static void config(JavalinConfig config) {
        config.routes.get("/users", UsersController::getUsers);
        // TODO: configurar outras rotas
    }

    private static void getUsers(Context ctx) {
        // TODO: implementar consulta aos recursos
        ctx.result("Lista de Usuários");
    }
}
