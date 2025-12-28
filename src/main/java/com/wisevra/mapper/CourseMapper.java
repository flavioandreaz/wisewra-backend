package com.wisevra.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import com.wisevra.domain.Course;
import com.wisevra.response.CourseResponse;
import com.wisevra.dto.CourseDTO;
import java.util.List;

@Mapper(uses = {TagMapper.class, ModuleMapper.class, CompletedLessonMapper.class})
public interface CourseMapper {
    CourseMapper INSTANCE = Mappers.getMapper(CourseMapper.class);

    @Mapping(target = "tags", source = "tags")
    @Mapping(target = "modules", source = "modules")
    @Mapping(target = "completedLessons", source = "completedLessons")
    CourseResponse toResponse(Course course);

    Course toEntity(CourseDTO dto);

    List<CourseResponse> toResponseList(List<Course> courses);
}
