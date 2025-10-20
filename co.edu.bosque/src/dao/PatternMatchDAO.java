package dao;

import model.PatternMatch;
import persistence.InMemoryStorage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PatternMatchDAO {
    private final InMemoryStorage<PatternMatch> storage;

    public PatternMatchDAO() {
        this.storage = new InMemoryStorage<>();
    }

    public PatternMatch save(PatternMatch match) {
        if (match.getId() == null) {
            match.setId(storage.generateId());
        }
        storage.save(match.getId(), match);
        return match;
    }

    public List<PatternMatch> saveAll(List<PatternMatch> matches) {
        List<PatternMatch> savedMatches = new ArrayList<>();
        for (PatternMatch match : matches) {
            savedMatches.add(save(match));
        }
        return savedMatches;
    }

    public Optional<PatternMatch> findById(Long id) {
        return storage.findById(id);
    }

    public List<PatternMatch> findByDocumentId(Long documentId) {
        return storage.findAll().stream()
                .filter(match -> match.getDocumentId().equals(documentId))
                .collect(Collectors.toList());
    }

    public List<PatternMatch> findByDocumentIdAndPattern(Long documentId, String pattern) {
        return storage.findAll().stream()
                .filter(match -> match.getDocumentId().equals(documentId)
                        && match.getPattern().equals(pattern))
                .collect(Collectors.toList());
    }

    public List<PatternMatch> findAll() {
        return storage.findAll();
    }

    public void deleteByDocumentId(Long documentId) {
        List<PatternMatch> toDelete = findByDocumentId(documentId);
        toDelete.forEach(match -> storage.delete(match.getId()));
    }

    public void delete(Long id) {
        storage.delete(id);
    }

    public int countByDocumentId(Long documentId) {
        return findByDocumentId(documentId).size();
    }
}
