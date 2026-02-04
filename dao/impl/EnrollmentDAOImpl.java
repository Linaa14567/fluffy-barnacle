////package E_learning.dao.impl;
//////
//////import E_learning.config.DbConfig;
//////import dao.EnrollmentDAO;
//////import config.DbConfig;
//////import model.Enrollment;
////
////import E_learning.config.Dbconfig;
////import E_learning.dao.EnrollmentDAO;
////import E_learning.model.Enrollment;
////
////import java.sql.*;
////import java.util.ArrayList;
////import java.util.List;
////
////public class EnrollmentDAOImpl implements EnrollmentDAO {
////    private final Dbconfig dbConfig;
////
////    public EnrollmentDAOImpl() {
////        this.dbConfig = (Dbconfig) Dbconfig.getInstance();
////    }
////
////    @Override
////    public Enrollment create(Enrollment enrollment) {
////        String sql = "INSERT INTO enrollments (course_id, student_name, email, enroll_date, " +
////                "payment_method, payment_status, is_deleted, created_at, updated_at) " +
////                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING enrollment_id";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            pstmt.setInt(1, enrollment.getCourseId());
////            pstmt.setString(2, enrollment.getStudentName());
////            pstmt.setString(3, enrollment.getEmail());
////            pstmt.setDate(4, Date.valueOf(enrollment.getEnrollDate()));
////            pstmt.setString(5, enrollment.getPaymentMethod());
////            pstmt.setString(6, enrollment.getPaymentStatus());
////            pstmt.setBoolean(7, enrollment.getIsDeleted());
////            pstmt.setTimestamp(8, Timestamp.valueOf(enrollment.getCreatedAt()));
////            pstmt.setTimestamp(9, Timestamp.valueOf(enrollment.getUpdatedAt()));
////
////            ResultSet rs = pstmt.executeQuery();
////            if (rs.next()) {
////                enrollment.setEnrollmentId(rs.getInt("enrollment_id"));
////                return enrollment;
////            }
////        } catch (SQLException e) {
////            System.err.println("Error creating enrollment: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return null;
////    }
////
////    @Override
////    public Enrollment getById(Integer id) {
////        String sql = "SELECT e.*, c.course_name " +
////                "FROM enrollments e " +
////                "LEFT JOIN courses c ON e.course_id = c.course_id " +
////                "WHERE e.enrollment_id = ? AND e.is_deleted = false";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            pstmt.setInt(1, id);
////            ResultSet rs = pstmt.executeQuery();
////
////            if (rs.next()) {
////                return mapResultSetToEnrollment(rs);
////            }
////        } catch (SQLException e) {
////            System.err.println("Error getting enrollment by ID: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return null;
////    }
////
////    @Override
////    public boolean updatePaymentStatus(Integer enrollmentId, String paymentStatus) {
////        String sql = "UPDATE enrollments SET payment_status = ?, updated_at = ? " +
////                "WHERE enrollment_id = ? AND is_deleted = false";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            pstmt.setString(1, paymentStatus);
////            pstmt.setTimestamp(2, Timestamp.valueOf(java.time.LocalDateTime.now()));
////            pstmt.setInt(3, enrollmentId);
////
////            return pstmt.executeUpdate() > 0;
////        } catch (SQLException e) {
////            System.err.println("Error updating payment status: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return false;
////    }
////
////    @Override
////    public List<Enrollment> searchByCourseId(Integer courseId) {
////        List<Enrollment> enrollments = new ArrayList<>();
////        String sql = "SELECT e.*, c.course_name " +
////                "FROM enrollments e " +
////                "LEFT JOIN courses c ON e.course_id = c.course_id " +
////                "WHERE e.course_id = ? AND e.is_deleted = false " +
////                "ORDER BY e.enroll_date DESC";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            pstmt.setInt(1, courseId);
////            ResultSet rs = pstmt.executeQuery();
////
////            while (rs.next()) {
////                enrollments.add(mapResultSetToEnrollment(rs));
////            }
////        } catch (SQLException e) {
////            System.err.println("Error searching enrollments by course ID: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return enrollments;
////    }
////
////    @Override
////    public List<Enrollment> searchByStudentName(String studentName) {
////        List<Enrollment> enrollments = new ArrayList<>();
////        String sql = "SELECT e.*, c.course_name " +
////                "FROM enrollments e " +
////                "LEFT JOIN courses c ON e.course_id = c.course_id " +
////                "WHERE LOWER(e.student_name) LIKE LOWER(?) AND e.is_deleted = false " +
////                "ORDER BY e.enroll_date DESC";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            pstmt.setString(1, "%" + studentName + "%");
////            ResultSet rs = pstmt.executeQuery();
////
////            while (rs.next()) {
////                enrollments.add(mapResultSetToEnrollment(rs));
////            }
////        } catch (SQLException e) {
////            System.err.println("Error searching enrollments by student name: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return enrollments;
////    }
////
////    @Override
////    public List<Enrollment> searchByPaymentStatus(String paymentStatus) {
////        List<Enrollment> enrollments = new ArrayList<>();
////        String sql = "SELECT e.*, c.course_name " +
////                "FROM enrollments e " +
////                "LEFT JOIN courses c ON e.course_id = c.course_id " +
////                "WHERE e.payment_status = ? AND e.is_deleted = false " +
////                "ORDER BY e.enroll_date DESC";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            pstmt.setString(1, paymentStatus);
////            ResultSet rs = pstmt.executeQuery();
////
////            while (rs.next()) {
////                enrollments.add(mapResultSetToEnrollment(rs));
////            }
////        } catch (SQLException e) {
////            System.err.println("Error searching enrollments by payment status: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return enrollments;
////    }
////
////    @Override
////    public List<Enrollment> getAll() {
////        List<Enrollment> enrollments = new ArrayList<>();
////        String sql = "SELECT e.*, c.course_name " +
////                "FROM enrollments e " +
////                "LEFT JOIN courses c ON e.course_id = c.course_id " +
////                "WHERE e.is_deleted = false " +
////                "ORDER BY e.enroll_date DESC";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            ResultSet rs = pstmt.executeQuery();
////
////            while (rs.next()) {
////                enrollments.add(mapResultSetToEnrollment(rs));
////            }
////        } catch (SQLException e) {
////            System.err.println("Error getting all enrollments: " + e.getMessage());
////            e.printStackTrace();
////        }
////        return enrollments;
////    }
////
////    private Enrollment mapResultSetToEnrollment(ResultSet rs) throws SQLException {
////        Enrollment enrollment = new Enrollment();
////        enrollment.setEnrollmentId(rs.getInt("enrollment_id"));
////        enrollment.setCourseId(rs.getInt("course_id"));
////        enrollment.setStudentName(rs.getString("student_name"));
////        enrollment.setEmail(rs.getString("email"));
////        enrollment.setEnrollDate(rs.getDate("enroll_date").toLocalDate());
////        enrollment.setPaymentMethod(rs.getString("payment_method"));
////        enrollment.setPaymentStatus(rs.getString("payment_status"));
////        enrollment.setIsDeleted(rs.getBoolean("is_deleted"));
////        enrollment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
////        enrollment.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
////
////        // Set course name if available from join
////        String courseName = rs.getString("course_name");
////        if (courseName != null) {
////            enrollment.setCourseName(courseName);
////        }
////
////        return enrollment;
////    }
////}
//
//
//package E_learning.dao.impl;
//
//import E_learning.config.Dbconfig;
//import E_learning.dao.EnrollmentDAO;
//import E_learning.model.Enrollment;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class EnrollmentDAOImpl implements EnrollmentDAO {
//    private final Dbconfig dbConfig;
//
//    public EnrollmentDAOImpl() {
//        this.dbConfig = (Dbconfig) Dbconfig.getInstance();
//    }
//
//    @Override
//    public Enrollment create(Enrollment enrollment) {
//        String sql = "INSERT INTO enrollments (course_id, student_name, email, enroll_date, " +
//                "payment_method, payment_status, is_deleted, created_at, updated_at) " +
//                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING enrollment_id";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setInt(1, enrollment.getCourseId());
//            pstmt.setString(2, enrollment.getStudentName());
//            pstmt.setString(3, enrollment.getEmail());
//            pstmt.setDate(4, Date.valueOf(enrollment.getEnrollDate()));
//            pstmt.setString(5, enrollment.getPaymentMethod());
//            pstmt.setString(6, enrollment.getPaymentStatus());
//
//            // កែសម្រួល៖ ប្តូរពី setBoolean ទៅ setInt សម្រាប់ PostgreSQL integer column
//            pstmt.setInt(7, enrollment.getIsDeleted() ? 1 : 0);
//
//            pstmt.setTimestamp(8, Timestamp.valueOf(enrollment.getCreatedAt()));
//            pstmt.setTimestamp(9, Timestamp.valueOf(enrollment.getUpdatedAt()));
//
//            ResultSet rs = pstmt.executeQuery();
//            if (rs.next()) {
//                enrollment.setEnrollmentId(rs.getInt("enrollment_id"));
//                return enrollment;
//            }
//        } catch (SQLException e) {
//            System.err.println("Error creating enrollment: " + e.getMessage());
//        }
//        return null;
//    }
//
//    @Override
//    public Enrollment getById(Integer id) {
//        // កែសម្រួល៖ ប្រើ is_deleted = 0 ជំនួសឱ្យ false
//        String sql = "SELECT e.*, c.course_name " +
//                "FROM enrollments e " +
//                "LEFT JOIN courses c ON e.course_id = c.course_id " +
//                "WHERE e.enrollment_id = ? AND e.is_deleted = 0";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setInt(1, id);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                return mapResultSetToEnrollment(rs);
//            }
//        } catch (SQLException e) {
//            System.err.println("Error getting enrollment by ID: " + e.getMessage());
//        }
//        return null;
//    }
//
//    @Override
//    public boolean updatePaymentStatus(Integer enrollmentId, String paymentStatus) {
//        // កែសម្រួល៖ ប្រើ is_deleted = 0
//        String sql = "UPDATE enrollments SET payment_status = ?, updated_at = ? " +
//                "WHERE enrollment_id = ? AND e.is_deleted = 0";
//
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setString(1, paymentStatus);
//            pstmt.setTimestamp(2, Timestamp.valueOf(java.time.LocalDateTime.now()));
//            pstmt.setInt(3, enrollmentId);
//
//            return pstmt.executeUpdate() > 0;
//        } catch (SQLException e) {
//            System.err.println("Error updating payment status: " + e.getMessage());
//        }
//        return false;
//    }
//
//    @Override
//    public List<Enrollment> searchByCourseId(Integer courseId) {
//        return List.of();
//    }
//
//    @Override
//    public List<Enrollment> searchByStudentName(String studentName) {
//        return List.of();
//    }
//
//    @Override
//    public List<Enrollment> searchByPaymentStatus(String paymentStatus) {
//        return List.of();
//    }
//
////    @Override
////    public List<Enrollment> getAll() {
////        List<Enrollment> enrollments = new ArrayList<>();
////        // កែសម្រួល៖ ប្រើ is_deleted = 0
////        String sql = "SELECT e.*, c.course_name " +
////                "FROM enrollments e " +
////                "LEFT JOIN courses c ON e.course_id = c.course_id " +
////                "WHERE e.is_deleted = 0 " +
////                "ORDER BY e.enroll_date DESC";
////
////        try (Connection conn = dbConfig.init();
////             PreparedStatement pstmt = conn.prepareStatement(sql)) {
////
////            ResultSet rs = pstmt.executeQuery();
////            while (rs.next()) {
////                enrollments.add(mapResultSetToEnrollment(rs));
////            }
////        } catch (SQLException e) {
////            System.err.println("Error getting all enrollments: " + e.getMessage());
////        }
////        return enrollments;
////    }
//
//    @Override
//    public List<Enrollment> getAll() {
//        List<Enrollment> enrollments = new ArrayList<>();
//        // ប្តូរ false ទៅជា 0 និងប្រាកដថាមាន Alias 'e'
//        String sql = "SELECT e.*, c.course_name FROM enrollments e " +
//                "LEFT JOIN courses c ON e.course_id = c.course_id " +
//                "WHERE e.is_deleted = 0 ORDER BY e.enroll_date DESC";
//
//        try (Connection conn = Dbconfig.init(); // ហៅតាមបែប Static
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            ResultSet rs = pstmt.executeQuery();
//            while (rs.next()) {
//                enrollments.add(mapResultSetToEnrollment(rs));
//            }
//        } catch (SQLException ex) { // ប្តូរឈ្មោះពី e ទៅ ex ដើម្បីកុំឱ្យច្រឡំជាមួយ alias ក្នុង SQL
//            System.err.println("Error getting all enrollments: " + ex.getMessage());
//        }
//        return enrollments;
//    }
//
//    private Enrollment mapResultSetToEnrollment(ResultSet rs) throws SQLException {
//        Enrollment enrollment = new Enrollment();
//        enrollment.setEnrollmentId(rs.getInt("enrollment_id"));
//        enrollment.setCourseId(rs.getInt("course_id"));
//        enrollment.setStudentName(rs.getString("student_name"));
//        enrollment.setEmail(rs.getString("email"));
//        enrollment.setEnrollDate(rs.getDate("enroll_date").toLocalDate());
//        enrollment.setPaymentMethod(rs.getString("payment_method"));
//        enrollment.setPaymentStatus(rs.getString("payment_status"));
//
//        // កែសម្រួល៖ អានតម្លៃពី Integer មកជា Boolean សម្រាប់ Java
//        enrollment.setIsDeleted(rs.getInt("is_deleted") == 1);
//
//        enrollment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
//        enrollment.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
//
//        String courseName = rs.getString("course_name");
//        if (courseName != null) {
//            enrollment.setCourseName(courseName);
//        }
//
//        return enrollment;
//    }
//
//    // ចំណុចផ្សេងទៀតដូចជា searchByCourseId និង searchByStudentName
//    // ក៏ត្រូវប្តូរ WHERE is_deleted = false ទៅជា is_deleted = 0 ដូចគ្នា។
//}


package E_learning.dao.impl;

import E_learning.config.Dbconfig;
import E_learning.dao.EnrollmentDAO;
import E_learning.model.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAOImpl implements EnrollmentDAO {
    private final Dbconfig dbConfig;

    public EnrollmentDAOImpl() {
        this.dbConfig = (Dbconfig) Dbconfig.getInstance();
    }

    @Override
    public Enrollment create(Enrollment enrollment) {
        String sql = "INSERT INTO enrollments (course_id, student_name, email, enroll_date, " +
                "payment_method, payment_status, is_deleted, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING enrollment_id";

        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, enrollment.getCourseId());
            pstmt.setString(2, enrollment.getStudentName());
            pstmt.setString(3, enrollment.getEmail());
            pstmt.setDate(4, Date.valueOf(enrollment.getEnrollDate()));
            pstmt.setString(5, enrollment.getPaymentMethod());
            pstmt.setString(6, enrollment.getPaymentStatus());

            // ដំណោះស្រាយ៖ ប្តូរពី setBoolean ទៅ setInt (0 ឬ 1)
            pstmt.setInt(7, enrollment.getIsDeleted() ? 1 : 0);

            pstmt.setTimestamp(8, Timestamp.valueOf(enrollment.getCreatedAt()));
            pstmt.setTimestamp(9, Timestamp.valueOf(enrollment.getUpdatedAt()));

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                enrollment.setEnrollmentId(rs.getInt("enrollment_id"));
                return enrollment;
            }
        } catch (SQLException ex) {
            System.err.println("Error creating enrollment: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public Enrollment getById(Integer id) {
        // ដំណោះស្រាយ៖ ប្រើ e.is_deleted = 0
        String sql = "SELECT e.*, c.course_name FROM enrollments e " +
                "LEFT JOIN courses c ON e.course_id = c.course_id " +
                "WHERE e.enrollment_id = ? AND e.is_deleted = 0";

        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToEnrollment(rs);
            }
        } catch (SQLException ex) {
            System.err.println("Error getting enrollment by ID: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public boolean updatePaymentStatus(Integer enrollmentId, String paymentStatus) {
        String sql = "UPDATE enrollments SET payment_status = ?, updated_at = ? " +
                "WHERE enrollment_id = ? AND is_deleted = 0";

        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, paymentStatus);
            pstmt.setTimestamp(2, Timestamp.valueOf(java.time.LocalDateTime.now()));
            pstmt.setInt(3, enrollmentId);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error updating payment status: " + ex.getMessage());
        }
        return false;
    }


//    public List<Enrollment> getAll() {
//        List<Enrollment> enrollments = new ArrayList<>();
//        // ដំណោះស្រាយ៖ ប្រើ e.is_deleted = 0 ជំនួសឱ្យ false
//        String sql = "SELECT e.*, c.course_name FROM enrollments e " +
//                "LEFT JOIN courses c ON e.course_id = c.course_id " +
//                "WHERE e.is_deleted = false ORDER BY e.enroll_date DESC";
//
//        try (Connection conn = Dbconfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            ResultSet rs = pstmt.executeQuery();
//            while (rs.next()) {
//                enrollments.add(mapResultSetToEnrollment(rs));
//            }
//        } catch (SQLException ex) {
//            System.err.println("Error getting all enrollments: " + ex.getMessage());
//        }
//        return enrollments;
//    }


    @Override
    public List<Enrollment> getAll() {
        List<Enrollment> enrollments = new ArrayList<>();
        // ✅ ប្រើ e.is_deleted = false (មិនមែនលេខ 0 ទេ)
        String sql = "SELECT e.*, c.course_name FROM enrollments e " +
                "LEFT JOIN courses c ON e.course_id = c.course_id " +
                "WHERE e.is_deleted = false ORDER BY e.enroll_date DESC";

        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                enrollments.add(mapResultSetToEnrollment(rs));
            }
        } catch (SQLException ex) {
            System.err.println("Error getting all enrollments: " + ex.getMessage());
        }
        return enrollments;
    }


    // --- បន្ថែម Method ស្វែងរក (Search) ដើម្បីឱ្យពេញលេញ ---

    @Override
    public List<Enrollment> searchByStudentName(String studentName) {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT e.*, c.course_name FROM enrollments e " +
                "LEFT JOIN courses c ON e.course_id = c.course_id " +
                "WHERE LOWER(e.student_name) LIKE LOWER(?) AND e.is_deleted = 0";

        try (Connection conn = Dbconfig.init();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + studentName + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                enrollments.add(mapResultSetToEnrollment(rs));
            }
        } catch (SQLException ex) {
            System.err.println("Error searching student: " + ex.getMessage());
        }
        return enrollments;
    }

    @Override
    public List<Enrollment> searchByCourseId(Integer courseId) { return new ArrayList<>(); }

    @Override
    public List<Enrollment> searchByPaymentStatus(String status) { return new ArrayList<>(); }

//    private Enrollment mapResultSetToEnrollment(ResultSet rs) throws SQLException {
//        Enrollment enrollment = new Enrollment();
//        enrollment.setEnrollmentId(rs.getInt("enrollment_id"));
//        enrollment.setCourseId(rs.getInt("course_id"));
//        enrollment.setStudentName(rs.getString("student_name"));
//        enrollment.setEmail(rs.getString("email"));
//        enrollment.setEnrollDate(rs.getDate("enroll_date").toLocalDate());
//        enrollment.setPaymentMethod(rs.getString("payment_method"));
//        enrollment.setPaymentStatus(rs.getString("payment_status"));
//
//        // ដំណោះស្រាយ៖ បម្លែងពី Integer ក្នុង DB មកជា Boolean ក្នុង Java
//        enrollment.setIsDeleted(rs.getInt("is_deleted") == 1);
//
//        enrollment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
//        enrollment.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
//
//        String courseName = rs.getString("course_name");
//        if (courseName != null) {
//            enrollment.setCourseName(courseName);
//        }
//
//        return enrollment;
//    }

    private Enrollment mapResultSetToEnrollment(ResultSet rs) throws SQLException {
        Enrollment enrollment = new Enrollment();
        enrollment.setEnrollmentId(rs.getInt("enrollment_id"));
        enrollment.setCourseId(rs.getInt("course_id"));
        enrollment.setStudentName(rs.getString("student_name"));
        enrollment.setEmail(rs.getString("email"));
        enrollment.setEnrollDate(rs.getDate("enroll_date").toLocalDate());
        enrollment.setPaymentMethod(rs.getString("payment_method"));
        enrollment.setPaymentStatus(rs.getString("payment_status"));

        // ✅ កែសម្រួលត្រង់នេះ៖ ប្តូរពី rs.getInt() មកជា rs.getBoolean()
        enrollment.setIsDeleted(rs.getBoolean("is_deleted"));

        enrollment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        enrollment.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());

        String courseName = rs.getString("course_name");
        if (courseName != null) {
            enrollment.setCourseName(courseName);
        }
        return enrollment;


    }

}