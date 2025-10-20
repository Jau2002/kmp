package service;

import dao.TextDocumentDAO;
import model.TextDocument;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileService {
    private TextDocumentDAO documentDAO;

    public FileService(TextDocumentDAO documentDAO) {
        this.documentDAO = documentDAO;
    }

    public TextDocument loadFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            throw new IOException("El archivo no existe: " + filePath);
        }

        if (!Files.isReadable(path)) {
            throw new IOException("El archivo no es legible: " + filePath);
        }

        String content = Files.readString(path);
        String fileName = path.getFileName().toString();

        TextDocument document = new TextDocument(null, fileName, filePath, content);
        return documentDAO.save(document);
    }

    public TextDocument getDocument(Long id) {
        return documentDAO.findById(id).orElseThrow(() -> new RuntimeException("Documento no encontrado con ID: " + id));
    }

    public void deleteDocument(Long id) {
        documentDAO.delete(id);
    }
}
