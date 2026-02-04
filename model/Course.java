//package E_learning.model;
//
//import E_learning.config.Dbconfig;
//
//import java.math.BigDecimal;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//public class Course {
//    private Integer course_id;
//    private String course_name;
//    private String description;
//    private String instructor;
//    private BigDecimal price;
//    private Integer duration; // in hours
//    private String level;
//    private Boolean isDeleted;
//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;
//
//    // Constructors
//    public Course() {
//        this.isDeleted = false;
//        this.createdAt = LocalDateTime.now();
//        this.updatedAt = LocalDateTime.now();
//    }
//
//    public Course(String course_name, String description, String instructor,
//                  BigDecimal price, Integer duration, String level) {
//        this();
//        this.course_name = course_name;
//        this.description = description;
//        this.instructor = instructor;
//        this.price = price;
//        this.duration = duration;
//        this.level = level;
//    }
//
//    // Getters and Setters
//    public Integer getcourse_id() {
//        return course_id;
//    }
//
//    public void setcourse_id(Integer course_id) {
//        this.course_id = course_id;
//    }
//
//    public String getcourse_name() {
//        return course_name;
//    }
//
//    public void setcourse_name(String course_name) {
//        this.course_name = course_name;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public String getInstructor() {
//        return instructor;
//    }
//
//    public void setInstructor(String instructor) {
//        this.instructor = instructor;
//    }
//
//    public BigDecimal getPrice() {
//        return price;
//    }
//
//    public void setPrice(BigDecimal price) {
//        this.price = price;
//    }
//
//    public Integer getDuration() {
//        return duration;
//    }
//
//    public void setDuration(Integer duration) {
//        this.duration = duration;
//    }
//
//    public String getLevel() {
//        return level;
//    }
//
//    public void setLevel(String level) {
//        this.level = level;
//    }
//
//    public Boolean getIsDeleted() {
//        return isDeleted;
//    }
//
//    public void setIsDeleted(Boolean isDeleted) {
//        this.isDeleted = isDeleted;
//    }
//
//    public LocalDateTime getCreatedAt() {
//        return createdAt;
//    }
//
//    public void setCreatedAt(LocalDateTime createdAt) {
//        this.createdAt = createdAt;
//    }
//
//    public LocalDateTime getUpdatedAt() {
//        return updatedAt;
//    }
//
//    public void setUpdatedAt(LocalDateTime updatedAt) {
//        this.updatedAt = updatedAt;
//    }
//
//    @Override
//    public String toString() {
//        return String.format("Course[ID=%d, Name=%s, Instructor=%s, Price=%.2f, Duration=%dh, Level=%s]",
//                course_id, course_name, instructor, price, duration, level);
//    }
//
//    @Override
//    public int getTotalCount() {
//        // កែសម្រួល SQL ត្រង់លក្ខខណ្ឌ is_deleted
//        String sql = "SELECT COUNT(*) as total FROM courses WHERE is_deleted = 0";
//
//        Dbconfig dbConfig = null;
//        try (Connection conn = dbConfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            ResultSet rs = pstmt.executeQuery();
//            if (rs.next()) {
//                return rs.getInt("total");
//            }
//        } catch (SQLException e) {
//            System.err.println("❌ Error getting total count: " + e.getMessage());
//        }
//        return 0;
//    }
//
//    @Override
//    public List<Course> getAllWithPagination(int page, int pageSize) {
//        List<Course> courses = new ArrayList<>();
//        int offset = (page - 1) * pageSize;
//
//        // ប្រើ is_deleted = 0 ជំនួសឱ្យ boolean
//        String sql = "SELECT * FROM courses WHERE is_deleted = 0 " +
//                "ORDER BY created_at DESC LIMIT ? OFFSET ?";
//
//        Dbconfig dbConfig = null;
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
//            System.err.println("❌ Error getting courses: " + e.getMessage());
//        }
//        return courses;
//    }
//
//    private Course mapResultSetToCourse(ResultSet rs) {
//        return null;
//    }
//
//
//}

package E_learning.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Course {
    private Integer course_id;
    private String course_name;
    private String description;
    private String instructor;
    private BigDecimal price;
    private Integer duration;
    private String level;
    private Boolean isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public Course() {
        this.isDeleted = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Course(String course_name, String description, String instructor,
                  BigDecimal price, Integer duration, String level) {
        this();
        this.course_name = course_name;
        this.description = description;
        this.instructor = instructor;
        this.price = price;
        this.duration = duration;
        this.level = level;
    }

    // Getters and Setters (រក្សាទុកដូចដើមរបស់អ្នក)
    public Integer getcourse_id() { return course_id; }
    public void setcourse_id(Integer course_id) { this.course_id = course_id; }
    public String getcourse_name() { return course_name; }
    public void setcourse_name(String course_name) { this.course_name = course_name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public Boolean getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return String.format("Course[ID=%d, Name=%s, Instructor=%s, Price=%.2f, Duration=%dh, Level=%s]",
                course_id, course_name, instructor, price, duration, level);
    }

}