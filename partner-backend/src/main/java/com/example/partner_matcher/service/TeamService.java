package com.example.partner_matcher.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.partner_matcher.model.domain.Team;
import com.example.partner_matcher.model.domain.User;

/**
* @author yang
* @description 针对表【team(队伍表)】的数据库操作Service
* @createDate 2025-11-20 20:42:45
*/
public interface TeamService extends IService<Team> {

    /**
     * 新建队伍
     * @param team
     * @param loginUser
     * @return
     */
    long addTeam(Team team, User loginUser);

}
