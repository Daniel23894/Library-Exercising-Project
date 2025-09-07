package com.example.libraryexercisingproject.common;

import java.util.List;

public record WorkDto(Long id, String title, String workType, String details, String authors,
                      List<EditionDto> editions, String subjects) {
}
