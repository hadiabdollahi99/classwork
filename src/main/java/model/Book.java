package model;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Book {
    private String title;
    private String author;
    private double price;
    private int stock;
}


