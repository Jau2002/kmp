package service;

import dao.PatternMatchDAO;
import model.PatternMatch;
import model.TextDocument;

import java.util.ArrayList;
import java.util.List;

public class PatternSearchService {
    private KMPAlgorithmService kmpService;
    private PatternMatchDAO matchDAO;

    public PatternSearchService(KMPAlgorithmService kmpService, PatternMatchDAO matchDAO) {
        this.kmpService = kmpService;
        this.matchDAO = matchDAO;
    }

    public List<PatternMatch> searchPattern(TextDocument document, String pattern) {
        if (document == null || pattern == null || pattern.isEmpty()) {
            return new ArrayList<>();
        }

        List<Integer> positions = kmpService.search(pattern, document.getContent());
        List<PatternMatch> matches = new ArrayList<>();

        for (Integer startIndex : positions) {
            int endIndex = startIndex + pattern.length();
            int lineNumber = kmpService.getLineNumber(document.getContent(), startIndex);
            String matchedText = document.getContent().substring(startIndex, endIndex);

            PatternMatch match = new PatternMatch(document.getId(), pattern, startIndex, endIndex, lineNumber, matchedText);

            matches.add(match);
        }

        // Guardar en DAO
        matchDAO.deleteByDocumentId(document.getId());
        return matchDAO.saveAll(matches);
    }

    public List<PatternMatch> getMatchesByDocument(Long documentId) {
        return matchDAO.findByDocumentId(documentId);
    }

    public int countMatches(Long documentId) {
        return matchDAO.findByDocumentId(documentId).size();
    }
}
