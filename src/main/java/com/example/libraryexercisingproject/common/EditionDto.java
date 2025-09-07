package com.example.libraryexercisingproject.common;

public record EditionDto(Long id, String editionNumber, int publicationYear, String format, PublisherDto publisher) {
}
