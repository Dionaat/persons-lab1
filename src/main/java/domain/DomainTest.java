package domain;

public class DomainTest {
    public static void main(String[] args) {
        // Создаём художника
        Artist artist = new Artist(1L, "Винсент ван Гог", "1853-03-30", "Нидерланды", "Постимпрессионизм");
        System.out.println(artist);
        
        // Создаём картину
        Painting painting = new Painting(1L, "Звёздная ночь", 1889, "Масло, холст", "Пейзаж", "73.7 × 92.1 см", artist.getId(), artist);
        System.out.println(painting);
        
        // Проверяем навигационное свойство
        System.out.println("Художник картины: " + painting.getArtistName());
    }
}