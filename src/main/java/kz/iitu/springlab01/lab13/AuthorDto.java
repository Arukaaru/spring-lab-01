package kz.iitu.springlab01.lab13;

import java.io.Serializable;

public record AuthorDto(Long id, String name, String bio) implements Serializable {}
