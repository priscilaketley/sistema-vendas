package br.edu.vendas.util;

import org.primefaces.model.file.UploadedFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.UUID;

public class ImagemUtil {

    public static final Path PASTA_IMAGENS =
            Paths.get(System.getProperty("user.home"),
                    "sistema-vendas", "imagens");

    private static final int LIMITE_TAMANHO = 5 * 1024 * 1024;

    public static String salvar(UploadedFile arquivo)
            throws IOException {

        if (arquivo == null || arquivo.getSize() == 0) {
            throw new IllegalArgumentException(
                    "Selecione uma imagem."
            );
        }

        if (arquivo.getSize() > LIMITE_TAMANHO) {
            throw new IllegalArgumentException(
                    "A imagem deve ter no máximo 5 MB."
            );
        }

        String nome = arquivo.getFileName();
        int ponto = nome.lastIndexOf('.');

        String extensao = ponto >= 0
                ? nome.substring(ponto).toLowerCase(Locale.ROOT)
                : "";

        if (!extensao.equals(".jpg") &&
                !extensao.equals(".jpeg") &&
                !extensao.equals(".png") &&
                !extensao.equals(".webp")) {

            throw new IllegalArgumentException(
                    "Formato de imagem não permitido."
            );
        }

        byte[] dados;

        try (InputStream entrada = arquivo.getInputStream()) {
            dados = entrada.readNBytes(LIMITE_TAMANHO + 1);
        }

        if (dados.length > LIMITE_TAMANHO) {
            throw new IllegalArgumentException(
                    "A imagem deve ter no máximo 5 MB."
            );
        }

        if (!validarConteudo(dados, extensao)) {
            throw new IllegalArgumentException(
                    "O conteúdo do arquivo não corresponde a uma imagem válida."
            );
        }

        Files.createDirectories(PASTA_IMAGENS);

        String nomeArquivo = UUID.randomUUID() + extensao;

        Files.write(PASTA_IMAGENS.resolve(nomeArquivo), dados);

        return nomeArquivo;
    }

    private static boolean validarConteudo(
            byte[] dados, String extensao) {

        if (dados.length < 12) {
            return false;
        }

        switch (extensao) {

            case ".jpg":
            case ".jpeg":
                return (dados[0] & 0xFF) == 0xFF &&
                        (dados[1] & 0xFF) == 0xD8 &&
                        (dados[2] & 0xFF) == 0xFF;

            case ".png":
                return (dados[0] & 0xFF) == 0x89 &&
                        dados[1] == 0x50 &&
                        dados[2] == 0x4E &&
                        dados[3] == 0x47 &&
                        dados[4] == 0x0D &&
                        dados[5] == 0x0A &&
                        dados[6] == 0x1A &&
                        dados[7] == 0x0A;

            case ".webp":
                return dados[0] == 'R' &&
                        dados[1] == 'I' &&
                        dados[2] == 'F' &&
                        dados[3] == 'F' &&
                        dados[8] == 'W' &&
                        dados[9] == 'E' &&
                        dados[10] == 'B' &&
                        dados[11] == 'P';

            default:
                return false;
        }
    }
}