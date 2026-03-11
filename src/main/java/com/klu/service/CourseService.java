package com.klu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.model.Course;

@Service
public class CourseService 
{
    List<Course> courses = new ArrayList<>();

    // Add course
    public Course addCourse(Course course)
    {
        courses.add(course);
        return course;
    }

    // Get all courses
    public List<Course> getAllCourses()
    {
        return courses;
    }

    // Update course
    public boolean updateCourse(int id, Course newCourse)
    {
        for(Course c : courses)
        {
            if(c.getCourseId() == id)
            {
                c.setTitle(newCourse.getTitle());
                c.setDuration(newCourse.getDuration());
                c.setFee(newCourse.getFee());
                return true;
            }
        }
        return false;
    }

    // Delete course
    public boolean deleteCourse(int id)
    {
        return courses.removeIf(c -> c.getCourseId() == id);
    }

    // Search by title
    public List<Course> searchByTitle(String title)
    {
        List<Course> result = new ArrayList<>();

        for(Course c : courses)
        {
            if(c.getTitle().toLowerCase().contains(title.toLowerCase()))
            {
                result.add(c);
            }
        }

        return result;
    }
}