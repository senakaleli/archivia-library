package com.senakaleli.archivia_library.dto;

import com.senakaleli.archivia_library.model.Author;
import jakarta.annotation.Nullable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DtoBookIU {

    @NotNull
    private String title;

    @NotNull
    private String isbn;

    @NotNull
    private String language;

    @NotNull
    private int publicationYear;

    @NotNull
    private int stock;

    @NotNull(message = "Yazar ID'si belirtilmelidir.")
    private Long authorId;


    private Long interpreterId;

    @NotNull(message = "Kategori listesi null olamaz.")
    private List<Long> categoryIds;

}
