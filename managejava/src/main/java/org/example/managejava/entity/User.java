package org.example.managejava.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("project") // 👈 新增
public class Project {
    @ExcelProperty("项目ID")
    @TableId(type = IdType.AUTO) // 👈 新增
    private Long id;

    // ... 下面的代码保持不变 ...
    @ExcelProperty("项目名称")
    private String projectName;
    // ... (省略其他字段和Getter/Setter，保持原样) ...
    // 记得保留 projectCategory 及其 Getter/Setter
    private String projectLevel;
    private String projectCategory;
    private String leaderName;
    private String leaderId;
    private String phone;
    private String advisorName;
    private Integer ranking;
    private Integer status;

    // ... Getter Setter 必须要有 ...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    public String getProjectLevel() { return projectLevel; }
    public void setProjectLevel(String projectLevel) { this.projectLevel = projectLevel; }
    public String getProjectCategory() { return projectCategory; }
    public void setProjectCategory(String projectCategory) { this.projectCategory = projectCategory; }
    public String getLeaderName() { return leaderName; }
    public void setLeaderName(String leaderName) { this.leaderName = leaderName; }
    public String getLeaderId() { return leaderId; }
    public void setLeaderId(String leaderId) { this.leaderId = leaderId; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAdvisorName() { return advisorName; }
    public void setAdvisorName(String advisorName) { this.advisorName = advisorName; }
    public Integer getRanking() { return ranking; }
    public void setRanking(Integer ranking) { this.ranking = ranking; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}