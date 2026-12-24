package com.example.library.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookDto {

    private String title;
    private String author;
    private String isbn;
    private int pages;
    private boolean available;
}
