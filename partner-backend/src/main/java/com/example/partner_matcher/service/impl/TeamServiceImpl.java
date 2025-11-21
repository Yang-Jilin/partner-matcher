package com.example.partner_matcher.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.partner_matcher.common.ErrorCode;
import com.example.partner_matcher.exception.BusinessException;
import com.example.partner_matcher.mapper.TeamMapper;
import com.example.partner_matcher.mapper.UserMapper;
import com.example.partner_matcher.model.domain.Team;
import com.example.partner_matcher.model.domain.User;
import com.example.partner_matcher.model.domain.UserTeam;
import com.example.partner_matcher.model.enums.TeamStatusEnum;
import com.example.partner_matcher.service.TeamService;
import com.example.partner_matcher.service.UserTeamService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

/**
* @author yang
* @description 针对表【team(队伍表)】的数据库操作Service实现
* @createDate 2025-11-20 20:42:45
*/
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team>
    implements TeamService{

    @Autowired
    private UserTeamService userTeamService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public long addTeam(Team team, User loginUser) {
        //   3. 校验信息
        //      1. 队伍人数 >1 且 <= 20
        int maxNum = Optional.ofNullable(team.getMaxNum()).orElse(0);
        if (maxNum < 1 || maxNum > 20) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍人数错误");
        }
        //      2. 队伍标题 <= 10
        String name = team.getName();
        if (StringUtils.isBlank(name) || name.length() > 10) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍标题长度错误");
        }
        //      3. 描述 <= 256
        String description = team.getDescription();
        if (StringUtils.isBlank(description) || description.length() > 256) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍描述错误");
        }
        //      4. status 是否公开，默认为 0（公开）
        int status = Optional.ofNullable(team.getStatus()).orElse(0);
        TeamStatusEnum statusEnum = TeamStatusEnum.getEnumByValue(status);
        if (statusEnum == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "队伍状态错误");
        }
        //      5. 如果加密，一定要有密码，且密码 <= 16
        String password = team.getPassword();
        if (statusEnum == TeamStatusEnum.SECRET && password.isEmpty()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "加密队伍未设置密码");
        }
        if (statusEnum == TeamStatusEnum.SECRET && password.length() > 16) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "密码长度过长");
        }
        //      6. 过期时间 > 当前时间
        Date expireTime = team.getExpireTime();
        if (expireTime.before(new Date())) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "过期时间错误");
        }
        //      7. 用户最多创建 5 个队伍
        // TODO 有bug，可能同时创建100个队伍
        QueryWrapper<Team> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", team.getUserId());
        int count = this.count(queryWrapper);
        if (count >= 5) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "创建队伍数过多");
        }
        //   4. 插入队伍信息到队伍表
        team.setId(null);
        boolean saved = this.save(team);
        if (!saved) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "创建队伍失败");
        }
        //   5. 插入用户队伍关系到关系表
        Long teamId = team.getId();
        UserTeam userTeam = new UserTeam();
        userTeam.setUserId(team.getUserId());
        userTeam.setTeamId(teamId);
        userTeam.setJoinTime(new Date());
        saved = userTeamService.save(userTeam);
        if (!saved) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "创建队伍失败");
        }
        return teamId;
    }
}




