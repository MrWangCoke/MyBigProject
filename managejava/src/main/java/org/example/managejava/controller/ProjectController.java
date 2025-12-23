package org.example.managejava.controller;

import com.alibaba.excel.EasyExcel;
import jakarta.servlet.http.HttpServletResponse;
import org.example.managejava.common.Result;
import org.example.managejava.entity.Project;
import org.example.managejava.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/project") // ✅ 关键：定义了父路径 /api/project
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // 1. 获取列表接口 (修复 404 问题)
    @GetMapping("/list")
    public Result list() {
        return Result.success(projectService.list());
    }

    // 2. 新增/提交项目接口 (让学生能提交)
    @PostMapping("/add")
    public Result add(@RequestBody Project project) {
        projectService.add(project);
        return Result.success("提交成功");
    }

    // 3. 批量审核/修改接口
    @PostMapping("/audit")
    public Result audit(@RequestBody List<Project> projects) {
        // 更新内存中的数据
        projectService.updateList(projects);
        return Result.success("操作成功");
    }

    // 4. 导出接口
    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("项目表", StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), Project.class).sheet("项目列表").doWrite(projectService.list());
    }
}