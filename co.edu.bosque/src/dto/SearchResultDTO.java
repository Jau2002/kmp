package dto;

import java.util.List;

public class SearchResultDTO {
    private Long documentId;
    private String pattern;
    private Integer totalMatches;
    private List<PatternMatchDTO> matches;
    private Long searchTimeMs;

    public SearchResultDTO() {
    }

    public SearchResultDTO(Long documentId, String pattern, Integer totalMatches, List<PatternMatchDTO> matches, Long searchTimeMs) {
        this.documentId = documentId;
        this.pattern = pattern;
        this.totalMatches = totalMatches;
        this.matches = matches;
        this.searchTimeMs = searchTimeMs;
    }

    // Getters y Setters
    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    public Integer getTotalMatches() {
        return totalMatches;
    }

    public void setTotalMatches(Integer totalMatches) {
        this.totalMatches = totalMatches;
    }

    public List<PatternMatchDTO> getMatches() {
        return matches;
    }

    public void setMatches(List<PatternMatchDTO> matches) {
        this.matches = matches;
    }

    public Long getSearchTimeMs() {
        return searchTimeMs;
    }

    public void setSearchTimeMs(Long searchTimeMs) {
        this.searchTimeMs = searchTimeMs;
    }
}
