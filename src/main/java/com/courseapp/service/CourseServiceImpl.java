package com.courseapp.service;

import com.courseapp.exception.ResourceNotFoundException;
import com.courseapp.model.Course;
import com.courseapp.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Override
    public Course createCourse(Course course) {
        // Check if course code already exists
        if (courseRepository.existsByCourseCode(course.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists: " + course.getCourseCode());
        }
        return courseRepository.save(course);
    }
    
    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    
    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }
    
    @Override
    public Course updateCourse(Long id, Course courseDetails) {
        Course course = getCourseById(id);
        
        // Check if the new course code already exists (and it's not the same course)
        if (!course.getCourseCode().equals(courseDetails.getCourseCode()) 
                && courseRepository.existsByCourseCode(courseDetails.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists: " + courseDetails.getCourseCode());
        }
        
        course.setCourseCode(courseDetails.getCourseCode());
        course.setCourseName(courseDetails.getCourseName());
        
        return courseRepository.save(course);
    }
    
    @Override
    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courseRepository.delete(course);
    }
}