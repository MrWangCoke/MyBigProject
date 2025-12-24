package org.example.managejava.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.managejava.entity.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 啥都不用写，BaseMapper 帮你搞定了一切增删改查
}