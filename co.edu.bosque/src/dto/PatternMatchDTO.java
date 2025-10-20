package dto;

public class PatternMatchDTO {
    private Long id, documentId;
    private String pattern, matchedText;
    private Integer startIndex, endIndex, lineNumber;

    public PatternMatchDTO() {
    }

    public PatternMatchDTO(Long id, String pattern, Integer startIndex, Integer endIndex,
                           Integer lineNumber, String matchedText) {
        this.id = id;
        this.pattern = pattern;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.lineNumber = lineNumber;
        this.matchedText = matchedText;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    public Integer getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(Integer startIndex) {
        this.startIndex = startIndex;
    }

    public Integer getEndIndex() {
        return endIndex;
    }

    public void setEndIndex(Integer endIndex) {
        this.endIndex = endIndex;
    }

    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getMatchedText() {
        return matchedText;
    }

    public void setMatchedText(String matchedText) {
        this.matchedText = matchedText;
    }
}
