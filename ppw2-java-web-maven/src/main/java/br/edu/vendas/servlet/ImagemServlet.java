package br.edu.vendas.servlet;

import br.edu.vendas.util.ImagemUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@WebServlet("/imagens/*")
public class ImagemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        String caminho = request.getPathInfo();

        if (caminho == null || caminho.length() <= 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String nome = caminho.substring(1);

        if (!nome.matches(
                "[a-f0-9-]{36}\\.(jpg|jpeg|png|webp)")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        Path arquivo = ImagemUtil.PASTA_IMAGENS.resolve(nome);

        if (!Files.isRegularFile(arquivo)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String tipo;

        if (nome.endsWith(".png")) {
            tipo = "image/png";
        } else if (nome.endsWith(".webp")) {
            tipo = "image/webp";
        } else {
            tipo = "image/jpeg";
        }

        response.setContentType(tipo);
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setContentLengthLong(Files.size(arquivo));

        Files.copy(arquivo, response.getOutputStream());
    }
}