package dto;

public class TextDocumentDTO {
    private Long id, fileSize;
    private String fileName, filePath, content, loadedAt;

    public TextDocumentDTO() {
    }

    public TextDocumentDTO(Long id, String fileName, String filePath, String content, Long fileSize, String loadedAt) {
        this.id = id;
        this.fileName = fileName;
        this.filePath = filePath;
        this.content = content;
        this.fileSize = fileSize;
        this.loadedAt = loadedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getLoadedAt() {
        return loadedAt;
    }

    public void setLoadedAt(String loadedAt) {
        this.loadedAt = loadedAt;
    }
}
