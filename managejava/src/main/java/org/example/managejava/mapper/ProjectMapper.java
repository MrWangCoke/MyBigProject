package org.example.managejava.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.managejava.entity.Project;

@Mapper
public interface ProjectMapper extends BaseMapper<Project> {
}