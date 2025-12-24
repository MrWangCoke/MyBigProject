package org.example.managejava.service;

import org.example.managejava.entity.Project;
import org.example.managejava.mapper.ProjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectMapper projectMapper;

    // 查询所有项目
    public List<Project> list() {
        return projectMapper.selectList(null); // select * from project
    }

    // 新增项目
    public void add(Project project) {
        // 默认状态和排名
        if(project.getStatus() == null) project.setStatus(0);
        if(project.getRanking() == null) project.setRanking(999);
        projectMapper.insert(project);
    }

    // 批量更新 (用于审核、修改排名)
    public void updateList(List<Project> projects) {
        for (Project p : projects) {
            projectMapper.updateById(p); // 根据ID更新
        }
    }
}