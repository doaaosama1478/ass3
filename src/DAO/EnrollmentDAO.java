package DAO;




import Config.DBConnection;
import Models.Enrollment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public boolean addEnrollment(Enrollment e) {

        String sql =
        "INSERT INTO enrollment(student_id,course_id,enrollment_date) VALUES(?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            ps.setDate(3, Date.valueOf(e.getEnrollmentDate()));

            return ps.executeUpdate() > 0;

        } catch(Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public boolean updateEnrollment(Enrollment e) {

        String sql =
        "UPDATE enrollment SET student_id=?, course_id=?, enrollment_date=? WHERE enrollment_id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            ps.setDate(3, Date.valueOf(e.getEnrollmentDate()));
            ps.setInt(4, e.getEnrollmentId());

            return ps.executeUpdate() > 0;

        } catch(Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public boolean deleteEnrollment(int id) {

        String sql =
        "DELETE FROM enrollment WHERE enrollment_id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch(Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public List<Enrollment> getAllEnrollments() {

        List<Enrollment> list = new ArrayList<>();

        String sql = "SELECT * FROM enrollment";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {

                Enrollment e = new Enrollment();

                e.setEnrollmentId(rs.getInt("enrollment_id"));
                e.setStudentId(rs.getInt("student_id"));
                e.setCourseId(rs.getInt("course_id"));
                e.setEnrollmentDate(
                        rs.getDate("enrollment_date")
                                .toLocalDate());

                list.add(e);
            }

        } catch(Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    public boolean isDuplicate(int studentId,int courseId) {

        String sql =
        "SELECT * FROM enrollment WHERE student_id=? AND course_id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch(Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }
}