package E_learning.dao;


import E_learning.model.Course;
//import model.Course;
import java.util.List;

public interface CourseDAO {
    static int deleteByCode(String code) {
        return 0;
    }

    static List<Course> findAll() {
        return List.of();
    }

    /**
     * Create a new course
     */
    Course create(Course course);

    /**
     * Get course by ID
     */
    Course getById(Integer id);

    /**
     * Update existing course
     */
    boolean update(Course course);

    /**
     * Soft delete course (set is_deleted = true)
     */
    boolean delete(Integer id);

    /**
     * Get all active courses with pagination
     */
    List<Course> getAllWithPagination(int page, int pageSize);

    /**
     * Get total count of active courses
     */
    int getTotalCount();
}

