package filechinh;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FileService {

    Connection conn;

    public FileService() {
        conn = Database.connect();
    }

    public void sendFile(File file, String receiver) {

        try {

            String sql = "INSERT INTO files(receiver,filename,filepath) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, receiver);
            ps.setString(2, file.getName());
            ps.setString(3, file.getAbsolutePath());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public ResultSet getFiles() {

        try {

            String sql = "SELECT * FROM files";

            PreparedStatement ps = conn.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void deleteFile(int id) {

        try {

            String sql = "DELETE FROM files WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}