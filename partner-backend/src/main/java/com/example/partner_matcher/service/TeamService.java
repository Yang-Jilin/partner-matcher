package com.example.partner_matcher.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.partner_matcher.model.domain.Team;
import com.example.partner_matcher.model.domain.User;
import com.example.partner_matcher.model.domain.dto.TeamQuery;
import com.example.partner_matcher.model.domain.request.TeamDisbandRequest;
import com.example.partner_matcher.model.domain.request.TeamJoinRequest;
import com.example.partner_matcher.model.domain.request.TeamQuitRequest;
import com.example.partner_matcher.model.domain.request.TeamUpdateRequest;
import com.example.partner_matcher.model.domain.vo.TeamUserVO;
import com.example.partner_matcher.model.domain.vo.TeamVO;

import java.util.List;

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

    /**
     * 查询队伍
     * @param teamQuery
     * @param isAdmin
     * @return
     */
    List<TeamUserVO> listTeams(TeamQuery teamQuery, boolean isAdmin);

    /**
     * 查询用户的所有队伍
     * @param user
     * @return
     */
    List<TeamUserVO> listTeamsByUser(User user);

    /**
     * 修改队伍信息
     * @param teamUpdateRequest
     * @param loginUser
     * @return
     */
    boolean updateTeam(TeamUpdateRequest teamUpdateRequest,  User loginUser);

    /**
     * 用户加入队伍
     * @param teamJoinRequest
     * @param loginUser
     * @return
     */
    boolean joinTeam(TeamJoinRequest teamJoinRequest, User loginUser);

    /**
     * 用户退出队伍
     * @param teamQuitRequest
     * @param loginUser
     * @return
     */
    boolean quitTeam(TeamQuitRequest teamQuitRequest, User loginUser);

    /**
     * 队长解散队伍
     * @param teamDisbandRequest
     * @param loginUser
     * @return
     */
    boolean disbandTeam(TeamDisbandRequest teamDisbandRequest, User loginUser);

    /**
     * 根据队伍id获取队伍信息
     * 目前队伍成员不包括队长
     * @param teamId 队伍id
     * @param loginUser 登录用户
     * @return
     */
    TeamVO getTeamDetailById(Long teamId, User loginUser);
}
