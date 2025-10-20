package dao;

import model.TextDocument;
import persistence.InMemoryStorage;

import java.util.List;
import java.util.Optional;

public class TextDocumentDAO {
    private final InMemoryStorage<TextDocument> storage;

    public TextDocumentDAO() {
        this.storage = new InMemoryStorage<>();
    }

    public TextDocument save(TextDocument document) {
        if (document.getId() == null) {
            document.setId(storage.generateId());
        }
        storage.save(document.getId(), document);
        return document;
    }

    public Optional<TextDocument> findById(Long id) {
        return storage.findById(id);
    }

    public List<TextDocument> findAll() {
        return storage.findAll();
    }

    public void delete(Long id) {
        storage.delete(id);
    }

    public boolean exists(Long id) {
        return storage.exists(id);
    }

    public Optional<TextDocument> findByFilePath(String filePath) {
        return storage.findAll().stream()
                .filter(doc -> doc.getFilePath().equals(filePath))
                .findFirst();
    }
}
