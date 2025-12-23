package org.example.managejava.entity;

import com.alibaba.excel.annotation.ExcelProperty;

public class Project {
    @ExcelProperty("项目ID")
    private Long id;

    @ExcelProperty("项目名称")
    private String projectName;

    @ExcelProperty("项目级别")
    private String projectLevel; // 国家级/省级/校级

    // ✅ 关键点：必须要有这个字段
    @ExcelProperty("项目类别")
    private String projectCategory; // 创新训练/创业训练

    @ExcelProperty("负责人")
    private String leaderName;

    @ExcelProperty("学号")
    private String leaderId;

    @ExcelProperty("联系电话")
    private String phone;

    @ExcelProperty("指导老师")
    private String advisorName;

    @ExcelProperty("排名")
    private Integer ranking;

    @ExcelProperty("状态")
    private Integer status; // 0-审核中, 1-通过, 2-驳回

    // ⬇️ 必须要有 Getter 和 Setter 方法！
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getProjectLevel() { return projectLevel; }
    public void setProjectLevel(String projectLevel) { this.projectLevel = projectLevel; }

    // ✅ 关键点：必须要有这个 set 方法，报错就是因为缺了它！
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