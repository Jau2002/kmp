package controller;

import dao.PatternMatchDAO;
import dao.TextDocumentDAO;
import dto.PatternMatchDTO;
import dto.SearchResultDTO;
import dto.TextDocumentDTO;
import mapper.PatternMatchMapper;
import mapper.TextDocumentMapper;
import model.PatternMatch;
import model.TextDocument;
import service.FileService;
import service.KMPAlgorithmService;
import service.PatternSearchService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class TextAnalyzerController {
    private static TextAnalyzerController instance;

    private FileService fileService;
    private PatternSearchService searchService;

    private TextAnalyzerController() {
        // Inicializar todas las dependencias internamente
        TextDocumentDAO documentDAO = new TextDocumentDAO();
        PatternMatchDAO matchDAO = new PatternMatchDAO();

        KMPAlgorithmService kmpService = new KMPAlgorithmService();
        this.fileService = new FileService(documentDAO);
        this.searchService = new PatternSearchService(kmpService, matchDAO);
    }

    public static TextAnalyzerController getInstance() {
        if (instance == null) {
            instance = new TextAnalyzerController();
        }
        return instance;
    }

    // Constructor para inyección de dependencias (testing)
    public TextAnalyzerController(FileService fileService, PatternSearchService searchService) {
        this.fileService = fileService;
        this.searchService = searchService;
    }

    public TextDocumentDTO loadFile(String filePath) throws IOException {
        TextDocument document = fileService.loadFile(filePath);
        return TextDocumentMapper.toDTO(document);
    }

    public SearchResultDTO searchPattern(Long documentId, String pattern) {
        long startTime = System.currentTimeMillis();

        TextDocument document = fileService.getDocument(documentId);
        List<PatternMatch> matches = searchService.searchPattern(document, pattern);

        long endTime = System.currentTimeMillis();
        long searchTime = endTime - startTime;

        List<PatternMatchDTO> matchDTOs = matches.stream().map(PatternMatchMapper::toDTO).collect(Collectors.toList());

        return new SearchResultDTO(documentId, pattern, matches.size(), matchDTOs, searchTime);
    }

    public TextDocumentDTO getDocument(Long documentId) {
        TextDocument document = fileService.getDocument(documentId);
        return TextDocumentMapper.toDTO(document);
    }

    public List<PatternMatchDTO> getMatches(Long documentId) {
        List<PatternMatch> matches = searchService.getMatchesByDocument(documentId);
        return matches.stream().map(PatternMatchMapper::toDTO).collect(Collectors.toList());
    }

    public Integer getMatchCount(Long documentId) {
        return searchService.countMatches(documentId);
    }

    public void deleteDocument(Long documentId) {
        fileService.deleteDocument(documentId);
    }
}
