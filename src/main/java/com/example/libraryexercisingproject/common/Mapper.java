package com.example.libraryexercisingproject.common;

import com.example.libraryexercisingproject.catalog.model.Edition;
import com.example.libraryexercisingproject.catalog.model.Publisher;
import com.example.libraryexercisingproject.catalog.model.Work;
import com.example.libraryexercisingproject.catalog.model.WorkType;
import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/** Component to avoid creation of multiple instances of the same mapper */
@Component
public class Mapper {
    public PublisherDto toDto(Publisher publisher) {
        return new PublisherDto(publisher.getId(), publisher.getName(), publisher.getAddress(), publisher.getContactInfo());
    }

    public EditionDto toDto(Edition edition) {
        return new EditionDto(edition.getId(), edition.getEditionNumber(), edition.getYear(), edition.getFormat(), toDto(edition.getPublisher()));
    }

    public WorkDto toDto(Work work) {
        List<EditionDto> editionDtos = new ArrayList<>();

        for (Edition edition : work.getEditionList()) {
            EditionDto editionDto = toDto(edition);
            editionDtos.add(editionDto);
        }

        return new WorkDto(
                work.getId(),
                work.getTitle(),
                work.getWorkType().name(),
                work.getDetails(),
                work.getAuthors(),
                editionDtos,
                work.getSubjects()
        );
    }

    /** Convert DTO to Entity **/
    public Publisher toEntity(PublisherDto publisherDto){
        return new Publisher(publisherDto.id(), publisherDto.name(), publisherDto.address(), publisherDto.contactInfo());
    }

    /** When converting EditionDto to Edition entity, the Work field is set to null to avoid reference issues. **/
    public Edition toEntity(EditionDto editionDto){
        return new Edition(editionDto.id(), editionDto.editionNumber(), editionDto.publicationYear(), editionDto.format(), toEntity(editionDto.publisher()), null);
    }

    public Work toEntity(WorkDto workDto){
        // Convert dto itself
        Work work = new Work();

        work.setId(workDto.id());
        work.setTitle(workDto.title());
        work.setWorkType(WorkType.valueOf(workDto.workType()));
        work.setDetails(workDto.details());
        work.setAuthors(workDto.authors());
        work.setSubjects(workDto.subjects());

        // Convert and set the list of editions
        List<Edition> editionList = new ArrayList<>();
        for (EditionDto editionDto : workDto.editions()) {
            Edition edition = toEntity(editionDto);
            edition.setWork(work); // Set the back-reference to the Work entity
            editionList.add(edition);

        }
        work.setEditionList(editionList);
        return work;
    }
}
