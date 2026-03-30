package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import domain.Painting;
import exception.DAOException;

public class PaintingDbDAO implements RepositoryDAO<Painting> {
    
    private static final String SELECT_ALL = 
        "SELECT id, title, year, technique, genre, size, artist_id FROM paintings ORDER BY title ASC";
    private static final String SELECT_BY_ID = 
        "SELECT id, title, year, technique, genre, size, artist_id FROM paintings WHERE id = ?";
    private static final String INSERT = 
        "INSERT INTO paintings(title, year, technique, genre, size, artist_id) VALUES(?, ?, ?, ?, ?, ?)";
    private static final String DELETE = 
        "DELETE FROM paintings WHERE id = ?";
    
    private ConnectionBuilder builder = new DbConnectionBuilder();
    
    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }
    
    @Override
    public Long insert(Painting painting) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            
            pst.setString(1, painting.getTitle());
            if (painting.getYear() != null) {
                pst.setInt(2, painting.getYear());
            } else {
                pst.setNull(2, java.sql.Types.INTEGER);
            }
            pst.setString(3, painting.getTechnique());
            pst.setString(4, painting.getGenre());
            pst.setString(5, painting.getSize());
            if (painting.getArtistId() != null) {
                pst.setLong(6, painting.getArtistId());
            } else {
                pst.setNull(6, java.sql.Types.BIGINT);
            }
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
    public void update(Painting painting) throws DAOException {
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
    public Painting findById(Long id) throws DAOException {
        Painting painting = null;
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {
            
            pst.setLong(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                painting = fillPainting(rs);
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return painting;
    }
    
    @Override
    public List<Painting> findAll() throws DAOException {
        List<Painting> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            
            while (rs.next()) {
                list.add(fillPainting(rs));
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }
    
    private Painting fillPainting(ResultSet rs) throws SQLException {
        Painting painting = new Painting();
        painting.setId(rs.getLong("id"));
        painting.setTitle(rs.getString("title"));
        painting.setYear(rs.getInt("year"));
        painting.setTechnique(rs.getString("technique"));
        painting.setGenre(rs.getString("genre"));
        painting.setSize(rs.getString("size"));
        
        long artistId = rs.getLong("artist_id");
        if (!rs.wasNull()) {
            painting.setArtistId(artistId);
        }
        return painting;
    }
}