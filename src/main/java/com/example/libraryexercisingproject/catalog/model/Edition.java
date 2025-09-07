package com.example.libraryexercisingproject.catalog.model;

import jakarta.persistence.*;

@Entity
public class Edition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String editionNumber;
    private Integer publicationYear;
    private String format;

    @ManyToOne
    private Publisher publisher;

    @ManyToOne
    //@JoinColumn(name = "work_id")
    private Work work;

    public Edition(Long id, String editionNumber, Integer year, String format, Publisher publisher, Work work) {
        this.id = id;
        this.editionNumber = editionNumber;
        this.publicationYear = year;
        this.format = format;
        this.publisher = publisher;
        this.work = work;
    }

    public Publisher getPublisher() {
        return publisher;
    }

    public Work getWork() {
        return work;
    }

    public void setWork(Work work) {
        this.work = work;
    }

    public void setPublisher(Publisher publisher) {
        this.publisher = publisher;
    }

    public Edition(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEditionNumber() {
        return editionNumber;
    }

    public void setEditionNumber(String editionNumber) {
        this.editionNumber = editionNumber;
    }

    public Integer getYear() {
        return publicationYear;
    }

    public void setYear(Integer year) {
        this.publicationYear = year;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}