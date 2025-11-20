package com.example.partner_matcher.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.partner_matcher.mapper.TeamMapper;
import com.example.partner_matcher.model.domain.Team;
import com.example.partner_matcher.service.TeamService;
import org.springframework.stereotype.Service;

/**
* @author yang
* @description 针对表【team(队伍表)】的数据库操作Service实现
* @createDate 2025-11-20 20:42:45
*/
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team>
    implements TeamService{

}




