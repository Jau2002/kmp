package mapper;

import dto.PatternMatchDTO;
import model.PatternMatch;

public class PatternMatchMapper {
    public static PatternMatchDTO toDTO(PatternMatch entity) {
        if (entity == null) return null;

        return new PatternMatchDTO(entity.getId(), entity.getPattern(), entity.getStartIndex(), entity.getEndIndex(), entity.getLineNumber(), entity.getMatchedText());
    }

    public static PatternMatch toEntity(PatternMatchDTO dto) {
        if (dto == null) return null;

        PatternMatch entity = new PatternMatch();
        entity.setId(dto.getId());
        entity.setPattern(dto.getPattern());
        entity.setStartIndex(dto.getStartIndex());
        entity.setEndIndex(dto.getEndIndex());
        entity.setLineNumber(dto.getLineNumber());
        entity.setMatchedText(dto.getMatchedText());

        return entity;
    }
}
