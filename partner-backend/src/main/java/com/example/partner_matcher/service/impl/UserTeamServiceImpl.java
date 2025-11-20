package com.example.partner_matcher.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.partner_matcher.mapper.UserTeamMapper;
import com.example.partner_matcher.model.domain.UserTeam;
import com.example.partner_matcher.service.UserTeamService;
import org.springframework.stereotype.Service;

/**
* @author yang
* @description 针对表【user_team(用户-队伍关系表)】的数据库操作Service实现
* @createDate 2025-11-20 20:43:36
*/
@Service
public class UserTeamServiceImpl extends ServiceImpl<UserTeamMapper, UserTeam>
    implements UserTeamService{

}




