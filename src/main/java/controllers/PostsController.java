package controllers;

import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

public class PostsController {

    public static void config(JavalinConfig config) {
        config.routes.get("/posts", PostsController::getPosts);
        // TODO: configurar outras rotas
    }

    // GET /posts -> Lista de Posts
    private static void getPosts(Context context) {
        // TODO: implementar consulta aos recursos
        context.result("Lista de Posts");
    }

    // GET /posts/id -> Pegar 1 Post
    // POST /posts -> Criar 1 Post
    // PUT /posts/id -> Atualizar 1 Post
    // PATCH /posts/id -> Atualizar 1 Post
    // DELETE /posts/id -> Remover 1 Post
}
