//package E_learning.dao.impl;
//
//import E_learning.config.Dbconfig;
//import E_learning.dao.CourseDAO;
//import E_learning.model.Course;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class CourseDAOImpl implements CourseDAO {
//    private final Dbconfig dbConfig;
//
//    public CourseDAOImpl() {
//        this.dbConfig = (Dbconfig) Dbconfig.getInstance();
//    }
//
//    @Override
//    public Course create(Course course) {
//        String sql = "INSERT INTO courses (course_name, description, instructor, price, " +
//                "duration, level, is_deleted, created_at, updated_at) " +
//                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING course_id";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setString(1, course.getCourseName());
//            pstmt.setString(2, course.getDescription());
//            pstmt.setString(3, course.getInstructor());
//            pstmt.setBigDecimal(4, course.getPrice());
//            pstmt.setInt(5, course.getDuration());
//            pstmt.setString(6, course.getLevel());
//            pstmt.setBoolean(7, course.getIsDeleted());
//            pstmt.setTimestamp(8, Timestamp.valueOf(course.getCreatedAt()));
//            pstmt.setTimestamp(9, Timestamp.valueOf(course.getUpdatedAt()));
//
//            ResultSet rs = pstmt.executeQuery();
//            if (rs.next()) {
//                course.setCourseId(rs.getInt("course_id"));
//                return course;
//            }
//        } catch (SQLException e) {
//            System.err.println("Error creating course: " + e.getMessage());
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    @Override
//    public Course getById(Integer id) {
//        String sql = "SELECT * FROM courses WHERE course_id = ? AND is_deleted = false";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setInt(1, id);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                return mapResultSetToCourse(rs);
//            }
//        } catch (SQLException e) {
//            System.err.println("Error getting course by ID: " + e.getMessage());
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    @Override
//    public boolean update(Course course) {
//        String sql = "UPDATE courses SET course_name = ?, description = ?, instructor = ?, " +
//                "price = ?, duration = ?, level = ?, updated_at = ? " +
//                "WHERE course_id = ? AND is_deleted = false";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setString(1, course.getCourseName());
//            pstmt.setString(2, course.getDescription());
//            pstmt.setString(3, course.getInstructor());
//            pstmt.setBigDecimal(4, course.getPrice());
//            pstmt.setInt(5, course.getDuration());
//            pstmt.setString(6, course.getLevel());
//            pstmt.setTimestamp(7, Timestamp.valueOf(java.time.LocalDateTime.now()));
//            pstmt.setInt(8, course.getCourseId());
//
//            return pstmt.executeUpdate() > 0;
//        } catch (SQLException e) {
//            System.err.println("Error updating course: " + e.getMessage());
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    @Override
//    public boolean delete(Integer id) {
//        String sql = "UPDATE courses SET is_deleted = true, updated_at = ? WHERE course_id = ?";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setTimestamp(1, Timestamp.valueOf(java.time.LocalDateTime.now()));
//            pstmt.setInt(2, id);
//
//            return pstmt.executeUpdate() > 0;
//        } catch (SQLException e) {
//            System.err.println("Error deleting course: " + e.getMessage());
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    @Override
//    public List<Course> getAllWithPagination(int page, int pageSize) {
//        List<Course> courses = new ArrayList<>();
//        int offset = (page - 1) * pageSize;
//
//        String sql = "SELECT * FROM courses WHERE is_deleted = false " +
//                "ORDER BY created_at DESC LIMIT ? OFFSET ?";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setInt(1, pageSize);
//            pstmt.setInt(2, offset);
//
//            ResultSet rs = pstmt.executeQuery();
//            while (rs.next()) {
//                courses.add(mapResultSetToCourse(rs));
//            }
//        } catch (SQLException e) {
//            System.err.println("Error getting courses with pagination: " + e.getMessage());
//            e.printStackTrace();
//        }
//        return courses;
//    }
//
//    @Override
////    public int getTotalCount() {
////        String sql = "SELECT COUNT(*) as total FROM courses WHERE is_deleted = false";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            ResultSet rs = pstmt.executeQuery();
////            if (rs.next()) {
////                return rs.getInt("total");
////            }
////        } catch (SQLException e) {
////            System.err.println("Error getting total count: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return 0;
////    }
//
//
//    public int getTotalCount() {
//
//        String sql = "SELECT COUNT(*) as total FROM courses WHERE is_deleted = false::boolean";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            ResultSet rs = pstmt.executeQuery();
//            if (rs.next()) {
//                return rs.getInt("total");
//            }
//        } catch (SQLException e) {
//            System.err.println("Error getting total count: " + e.getMessage());
//
//        }
//        return 0;
//    }
//
//    private Course mapResultSetToCourse(ResultSet rs) throws SQLException {
//        Course course = new Course();
//        course.setCourseId(rs.getInt("course_id"));
//        course.setCourseName(rs.getString("course_name"));
//        course.setDescription(rs.getString("description"));
//        course.setInstructor(rs.getString("instructor"));
//        course.setPrice(rs.getBigDecimal("price"));
//        course.setDuration(rs.getInt("duration"));
//        course.setLevel(rs.getString("level"));
//        course.setIsDeleted(rs.getBoolean("is_deleted"));
//        course.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
//        course.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
//        return course;
//    }
//
//}
//
//
package E_learning.dao.impl;

import E_learning.config.Dbconfig; // ពិនិត្យមើលអក្ខរាវិរុទ្ធឈ្មោះ Class នេះឱ្យច្បាស់ (Dbconfig ឬ DbConfig)
import E_learning.dao.CourseDAO;
import E_learning.model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAOImpl implements CourseDAO {

    public CourseDAOImpl() {
        // មិនចាំបាច់បង្កើត Instance ថ្មីទេ បើវាជា Singleton
    }

    @Override
    public Course create(Course course) {
        String sql = "INSERT INTO courses (course_name, description, instructor, price, " +
                "duration, level, is_deleted, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP) RETURNING course_id";

        // ដំណោះស្រាយ៖ ហៅ Dbconfig.init() ជាលក្ខណៈ Static និងប្រើ try-with-resources
        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, course.getcourse_name());
            pstmt.setString(2, course.getDescription());
            pstmt.setString(3, course.getInstructor());
            pstmt.setBigDecimal(4, course.getPrice());
            pstmt.setInt(5, course.getDuration());
            pstmt.setString(6, course.getLevel());

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    course.setcourse_id(rs.getInt("course_id"));
                    return course;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating course: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Course getById(Integer id) {
        return null;
    }

    @Override
    public boolean update(Course course) {
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        return false;
    }

    @Override
    public List<Course> getAllWithPagination(int page, int pageSize) {
        List<Course> courses = new ArrayList<>();
        int offset = (page - 1) * pageSize;
        String sql = "SELECT * FROM courses WHERE is_deleted = 0 ORDER BY created_at DESC LIMIT ? OFFSET ?";

        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (conn == null) return courses; // បង្ការ NullPointerException

            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, offset);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    courses.add(mapResultSetToCourse(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return courses;
    }

    @Override
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) AS total FROM courses WHERE is_deleted = 0";

        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return 0;
    }

    // បង្កើត Method ជំនួយដើម្បីកុំឱ្យស្ទួនកូដ និងដោះស្រាយបញ្ហា Parameter 'rs' is never used
    private Course mapResultSetToCourse(ResultSet rs) throws SQLException {
        Course course = new Course();
        course.setcourse_id(rs.getInt("course_id"));
        course.setcourse_name(rs.getString("course_name"));
        course.setDescription(rs.getString("description"));
        course.setInstructor(rs.getString("instructor"));
        course.setPrice(rs.getBigDecimal("price"));
        course.setDuration(rs.getInt("duration"));
        course.setLevel(rs.getString("level"));
        course.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        course.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return course;
    }

    // បន្ថែម Method ផ្សេងៗដែលបាត់ក្នុង Interface (getById, update, delete) ដើម្បីបំបាត់ Override Error
}