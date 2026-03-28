package domain;

/**
 * Класс данных о художнике
 * Поля: ФИО, Дата рождения, Страна, Стиль
 */
public class Artist {
    
    // Идентификатор художника (первичный ключ)
    private Long id;
    
    // ФИО художника
    private String fullName;
    
    // Дата рождения
    private String birthDate;
    
    // Страна
    private String country;
    
    // Стиль (импрессионизм, реализм и т.д.)
    private String style;

    // ========== Конструкторы ==========
    
    public Artist() {
    }

    public Artist(String fullName, String birthDate, String country, String style) {
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.country = country;
        this.style = style;
    }

    public Artist(Long id, String fullName, String birthDate, String country, String style) {
        this.id = id;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.country = country;
        this.style = style;
    }

    // ========== Геттеры и сеттеры ==========
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    // ========== toString для отладки ==========
    
    @Override
    public String toString() {
        return "Artist{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", country='" + country + '\'' +
                ", style='" + style + '\'' +
                '}';
    }
}