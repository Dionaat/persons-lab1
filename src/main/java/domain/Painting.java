package domain;

/**
 * Класс данных о картине
 * Поля: Название, Год, Техника, Жанр, Размер
 */
public class Painting {
    
    // Идентификатор картины (первичный ключ)
    private Long id;
    
    // Название картины
    private String title;
    
    // Год создания
    private Integer year;
    
    // Техника (масло, акварель, холст и т.д.)
    private String technique;
    
    // Жанр (портрет, пейзаж, натюрморт и т.д.)
    private String genre;
    
    // Размер (например, "100x80 см")
    private String size;
    
    // Внешний ключ - ссылка на художника
    private Long artistId;
    
    // Навигационное свойство - объект художника
    private Artist artist;

    // ========== Конструкторы ==========
    
    public Painting() {
    }

    public Painting(String title, Integer year, String technique, String genre, String size, Artist artist) {
        this.title = title;
        this.year = year;
        this.technique = technique;
        this.genre = genre;
        this.size = size;
        this.artist = artist;
    }

    public Painting(String title, Integer year, String technique, String genre, String size, Long artistId, Artist artist) {
        this.title = title;
        this.year = year;
        this.technique = technique;
        this.genre = genre;
        this.size = size;
        this.artistId = artistId;
        this.artist = artist;
    }

    public Painting(Long id, String title, Integer year, String technique, String genre, String size, Long artistId, Artist artist) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.technique = technique;
        this.genre = genre;
        this.size = size;
        this.artistId = artistId;
        this.artist = artist;
    }

    // ========== Геттеры и сеттеры ==========
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getTechnique() {
        return technique;
    }

    public void setTechnique(String technique) {
        this.technique = technique;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Long getArtistId() {
        return artistId;
    }

    public void setArtistId(Long artistId) {
        this.artistId = artistId;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
    
    // Удобный геттер для имени художника
    public String getArtistName() {
        return (artist != null) ? artist.getFullName() : "Неизвестный";
    }

    // ========== toString для отладки ==========
    
    @Override
    public String toString() {
        return "Painting{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", technique='" + technique + '\'' +
                ", genre='" + genre + '\'' +
                ", size='" + size + '\'' +
                ", artistId=" + artistId +
                ", artistName='" + getArtistName() + '\'' +
                '}';
    }
}