package mapper;

import dto.TextDocumentDTO;
import model.TextDocument;

import java.time.format.DateTimeFormatter;

public class TextDocumentMapper {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static TextDocumentDTO toDTO(TextDocument entity) {
        if (entity == null) return null;

        return new TextDocumentDTO(entity.getId(), entity.getFileName(), entity.getFilePath(), entity.getContent(), entity.getFileSize(), entity.getLoadedAt() != null ? entity.getLoadedAt().format(FORMATTER) : null);
    }

    public static TextDocument toEntity(TextDocumentDTO dto) {
        if (dto == null) return null;

        TextDocument entity = new TextDocument();
        entity.setId(dto.getId());
        entity.setFileName(dto.getFileName());
        entity.setFilePath(dto.getFilePath());
        entity.setContent(dto.getContent());
        entity.setFileSize(dto.getFileSize());

        return entity;
    }
}
