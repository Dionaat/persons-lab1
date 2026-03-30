package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import domain.Artist;
import exception.DAOException;

public class ArtistDbDAO implements RepositoryDAO<Artist> {
    
    private static final String SELECT_ALL = 
        "SELECT id, full_name, birth_date, country, style FROM artists ORDER BY full_name ASC";
    private static final String SELECT_BY_ID = 
        "SELECT id, full_name, birth_date, country, style FROM artists WHERE id = ?";
    private static final String INSERT = 
        "INSERT INTO artists(full_name, birth_date, country, style) VALUES(?, ?, ?, ?)";
    private static final String DELETE = 
        "DELETE FROM artists WHERE id = ?";
    
    private ConnectionBuilder builder = new DbConnectionBuilder();
    
    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }
    
    @Override
    public Long insert(Artist artist) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            
            pst.setString(1, artist.getFullName());
            pst.setString(2, artist.getBirthDate());
            pst.setString(3, artist.getCountry());
            pst.setString(4, artist.getStyle());
            pst.executeUpdate();
            
            // Получаем сгенерированный ID
            ResultSet gk = pst.getGeneratedKeys();
            Long id = -1L;
            if (gk.next()) {
                id = gk.getLong("id");
            }
            gk.close();
            return id;
            
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }
    
    @Override
    public void update(Artist artist) throws DAOException {
        // Для лабы можно пока не реализовывать
    }
    
    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(DELETE)) {
            pst.setLong(1, id);
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }
    
    @Override
    public Artist findById(Long id) throws DAOException {
        Artist artist = null;
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {
            
            pst.setLong(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                artist = fillArtist(rs);
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return artist;
    }
    
    @Override
    public List<Artist> findAll() throws DAOException {
        List<Artist> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            
            while (rs.next()) {
                list.add(fillArtist(rs));
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }
    
    private Artist fillArtist(ResultSet rs) throws SQLException {
        Artist artist = new Artist();
        artist.setId(rs.getLong("id"));
        artist.setFullName(rs.getString("full_name"));
        artist.setBirthDate(rs.getString("birth_date"));
        artist.setCountry(rs.getString("country"));
        artist.setStyle(rs.getString("style"));
        return artist;
    }
}