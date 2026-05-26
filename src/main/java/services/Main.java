package services;

import controllers.AccountController;
import controllers.PostsController;
import controllers.UsersController;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;

public class Main {

    static void javalinConfig(JavalinConfig config) {
        AccountController.config(config);
        PostsController.config(config);
        UsersController.config(config);
    }
    public static void main(String[] args) {
        int porta = 7070; // Padrão 8080
        var app = Javalin.create(Main::javalinConfig);

        app.start(porta);
    }
}
