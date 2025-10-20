package model;

import java.time.LocalDateTime;

public class TextDocument {
    private Long id, fileSize;
    private String fileName, filePath, content;
    private LocalDateTime loadedAt;

    public TextDocument() {
    }

    public TextDocument(Long id, String fileName, String filePath, String content) {
        this.id = id;
        this.fileName = fileName;
        this.filePath = filePath;
        this.content = content;
        this.fileSize = (long) (content != null ? content.length() : 0);
        this.loadedAt = LocalDateTime.now();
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
        this.fileSize = (long) (content != null ? content.length() : 0);
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public java.time.LocalDateTime getLoadedAt() {
        return loadedAt;
    }

    public void setLoadedAt(java.time.LocalDateTime loadedAt) {
        this.loadedAt = loadedAt;
    }
}
