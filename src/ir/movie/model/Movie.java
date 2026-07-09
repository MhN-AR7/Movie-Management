package ir.movie.model;

import java.math.BigDecimal;

public class Movie {
    private Integer id;
    private String title;
    private String director;
    private String genre;
    private BigDecimal price;
    private Integer stock;

    public Movie(Integer id, String title, String director, String genre, BigDecimal price, Integer stock) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.price = price;
        this.stock = stock;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format("""
                        ID: %d | Title: %s | Director: %s
                        Genre: %s | Price: %.2f | stock: %d
                        """,
                id, title, director, genre, price, stock);
    }
}

