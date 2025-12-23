package org.example.managejava.service;

import org.example.managejava.entity.Project;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {
    // 模拟数据库（注意：重启后数据会清空）
    private List<Project> memoryDb = new ArrayList<>();

    public ProjectService() {
        // 初始化一条假数据，证明列表好使
        Project p = new Project();
        p.setId(1L);
        p.setProjectName("示例项目");
        p.setLeaderName("系统预设");
        p.setProjectLevel("校级");
        p.setProjectCategory("创新训练");
        p.setRanking(1);
        p.setStatus(0);
        memoryDb.add(p);
    }

    public List<Project> list() {
        return memoryDb;
    }

    // ✅ 新增：添加项目
    public void add(Project project) {
        // 模拟生成 ID
        project.setId(memoryDb.size() + 1L);
        // 默认为审核中
        project.setStatus(0);
        // 默认排名
        project.setRanking(memoryDb.size() + 1);
        memoryDb.add(project);
    }

    // ✅ 新增：更新列表 (用于审核和修改)
    public void updateList(List<Project> projects) {
        // 简单粗暴：这里只是模拟，实际应该根据ID去更新
        // 因为是内存List，Controller改的对象其实就是List里的对象，所以这里可能不需要写什么逻辑
        // 但为了严谨，可以在这里打印一下
        System.out.println("数据已更新，当前总数：" + memoryDb.size());
    }
}