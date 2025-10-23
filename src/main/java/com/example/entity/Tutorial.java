package com.example.entity;


import lombok.*;

import java.time.LocalDate;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Tutorial {
    private int id;
    private String title;
    private String author;
    private String url;
    private LocalDate publishedDate;

    // Custom constructor (without ID — for inserting new tutorials)
    public Tutorial(String title, String author, String url, LocalDate publishedDate) {
        this.title = title;
        this.author = author;
        this.url = url;
        this.publishedDate = publishedDate;
    }

    //  Override toString() manually
    @Override
    public String toString() {
        return "Tutorial{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", url='" + url + '\'' +
                ", publishedDate=" + publishedDate +
                '}';
    }

    //  Override equals() and hashCode() manually (based only on id)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tutorial tutorial = (Tutorial) o;
        return id == tutorial.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

