package com.example.partner_matcher.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.Query;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.partner_matcher.common.ErrorCode;
import com.example.partner_matcher.exception.BusinessException;
import com.example.partner_matcher.mapper.TeamMapper;
import com.example.partner_matcher.model.domain.Team;
import com.example.partner_matcher.model.domain.User;
import com.example.partner_matcher.model.domain.UserTeam;
import com.example.partner_matcher.model.domain.dto.TeamQuery;
import com.example.partner_matcher.model.domain.request.TeamDisbandRequest;
import com.example.partner_matcher.model.domain.request.TeamJoinRequest;
import com.example.partner_matcher.model.domain.request.TeamQuitRequest;
import com.example.partner_matcher.model.domain.request.TeamUpdateRequest;
import com.example.partner_matcher.model.domain.vo.TeamUserVO;
import com.example.partner_matcher.model.domain.vo.TeamVO;
import com.example.partner_matcher.model.domain.vo.UserVO;
import com.example.partner_matcher.model.enums.TeamStatusEnum;
import com.example.partner_matcher.service.TeamService;
import com.example.partner_matcher.service.UserService;
import com.example.partner_matcher.service.UserTeamService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Array;
import java.util.*;

/**
 * @author yang
 * @description 针对表【team(队伍表)】的数据库操作Service实现
 * @createDate 2025-11-20 20:42:45
 */
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team>
        implements TeamService {

    @Autowired
    private UserTeamService userTeamService;
    @Autowired
    private UserService userService;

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

    @Override
    public List<TeamUserVO> listTeams(TeamQuery teamQuery, boolean isAdmin) {
        QueryWrapper<Team> queryWrapper = new QueryWrapper<>();
        // 1. 从请求参数中取出队伍名称进行查询
        if (teamQuery != null) {
            // 根据队伍id查询
            Long id = teamQuery.getId();
            if (id != null && id > 0) {
                queryWrapper.eq("user_id", id);
            }
            // 3. 可以通过某个 关键词 同时对名称和描述进行查询
            // 根据关键词对队名和描述进行查询
            String searchText = teamQuery.getSearchText();
            if (StringUtils.isNotBlank(searchText)) {
                queryWrapper.like("name", searchText).or().like("description", searchText);
            }
            // 根据队名查询
            String name = teamQuery.getName();
            if (StringUtils.isNotBlank(name)) {
                queryWrapper.like("name", name);
            }
            // 根据描述查询
            String description = teamQuery.getDescription();
            if (StringUtils.isNotBlank(description)) {
                queryWrapper.like("description", description);
            }
            // 根据最大人数进行查询
            Integer maxNum = teamQuery.getMaxNum();
            if (maxNum != null && maxNum > 0) {
                queryWrapper.eq("max_num", maxNum);
            }
            // 根据队长id进行查询
            Long userId = teamQuery.getUserId();
            if (userId != null && userId > 0) {
                queryWrapper.eq("user_id", userId);
            }
            // 根据状态进行查询
            Integer status = teamQuery.getStatus();
            TeamStatusEnum statusEnum = TeamStatusEnum.getEnumByValue(status);
            if (statusEnum == null) {
                statusEnum = TeamStatusEnum.PUBLIC;
            }
            // 4. 只有管理员才能查看加密和非公开的队伍
            if (!isAdmin && statusEnum.equals(TeamStatusEnum.SECRET)) {
                throw new BusinessException(ErrorCode.NO_AUTH);
            }
            queryWrapper.eq("status", statusEnum.getValue());
        }
        // 2. 不是管理员和队长，不展示已过期的队伍
        if (!isAdmin) {
            queryWrapper.and(qw -> qw.gt("expire_time", new Date()).or().isNull("expire_time"));
        }
        List<Team> teamList = this.list(queryWrapper);
        if (CollectionUtils.isEmpty(teamList)) {
            return new ArrayList<>();
        }
        // 5. 关联查询队长的用户信息
        List<TeamUserVO> teamUserVOList = new ArrayList<>();
        for (Team team : teamList) {
            TeamUserVO teamUserVO = new TeamUserVO();
            Long userId = team.getUserId();
            if (userId == null) {
                continue;
            }
            BeanUtils.copyProperties(team, teamUserVO);
            User user = userService.getById(userId);
            // 用户脱敏
            if (user != null) {
                UserVO userVO = new UserVO();
                BeanUtils.copyProperties(user, userVO);
                teamUserVO.setCreateUser(userVO);
            }
            teamUserVOList.add(teamUserVO);
        }
        return teamUserVOList;
    }

    @Override
    public List<TeamUserVO> listTeamsByUser(User user) {
        if (user == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        Long userId = user.getId();
        QueryWrapper<UserTeam> userTeamWrapper = new QueryWrapper<>();
        userTeamWrapper.eq("user_id", userId);
        List<UserTeam> userTeamList = userTeamService.list(userTeamWrapper);
        ArrayList<TeamUserVO> teamUserVOList = new ArrayList<>();
        for (UserTeam userTeam : userTeamList) {
            Long teamId = userTeam.getTeamId();
            Team team = this.getById(teamId);
            if (team == null) {
                continue;
            }
            TeamUserVO teamUserVO = new TeamUserVO();
            BeanUtils.copyProperties(team, teamUserVO);
            User createUser = userService.getById(team.getUserId());
            UserVO userVO = new UserVO();
            BeanUtils.copyProperties(createUser, userVO);
            teamUserVO.setCreateUser(userVO);
            teamUserVOList.add(teamUserVO);
        }
        return teamUserVOList;
    }

    @Override
    public boolean updateTeam(TeamUpdateRequest teamUpdateRequest, User loginUser) {
        // 1. 判断请求参数是否为空
        if (teamUpdateRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        Long id = teamUpdateRequest.getId();
        if (id == null || id <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        // 2. 查询队伍是否存在
        Team oldTeam = this.getById(id);
        if (oldTeam == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR);
        }
        // 如果参数未输入，则默认不修改
        if (StringUtils.isBlank(teamUpdateRequest.getName())) {
            teamUpdateRequest.setName(oldTeam.getName());
        }
        if (StringUtils.isBlank(teamUpdateRequest.getDescription())) {
            teamUpdateRequest.setDescription(oldTeam.getDescription());
        }
        if (StringUtils.isBlank(teamUpdateRequest.getPassword())) {
            teamUpdateRequest.setPassword(oldTeam.getPassword());
        }
        if (teamUpdateRequest.getExpireTime() == null) {
            teamUpdateRequest.setExpireTime(oldTeam.getExpireTime());
        }
        // 3. 只有管理员和队长才可以修改
        boolean hasAuthority = oldTeam.getUserId().equals(loginUser.getId()) || userService.isAdmin(loginUser);
        if (!hasAuthority) {
            throw new BusinessException(ErrorCode.NO_AUTH);
        }
        // 4. 如果队伍加密，则需输入密码
        Integer status = teamUpdateRequest.getStatus();
        TeamStatusEnum statusEnum = TeamStatusEnum.getEnumByValue(status);
        if (statusEnum == null) {
            statusEnum = TeamStatusEnum.PUBLIC;
        }
        if (statusEnum.equals(TeamStatusEnum.SECRET)) {
            if (StringUtils.isBlank(teamUpdateRequest.getPassword())) {
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "加密队伍未输入密码");
            }
        }
        // TODO 5. 如果新值和老值一致就不用update

        // 6.更新
        Team updateTeam = new Team();

        BeanUtils.copyProperties(teamUpdateRequest, updateTeam);
        return this.updateById(updateTeam);
    }

    @Override
    public boolean joinTeam(TeamJoinRequest teamJoinRequest, User loginUser) {
        Long teamId = teamJoinRequest.getTeamId();
        Long userId = loginUser.getId();
        if (teamId == null ||  teamId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        // 1. 用户最多加入5个队伍
        long hasJoinedNum = countJoinedTeamsByUserId(userId);
        if (hasJoinedNum >= 5) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "用户加入队伍数已达上限");
        }
        // 2. 队伍必须存在，只能加入未满未过期的队伍
        Team queryTeam = this.getById(teamId);
        if (queryTeam == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "加入队伍不存在");
        }
        if (queryTeam.getExpireTime().before(new Date())) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "加入队伍已过期");
        }
        long teamUserCount = countTeamUserByTeamId(teamId);
        Integer maxNum = queryTeam.getMaxNum();
        if (maxNum == null || teamUserCount >= maxNum) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "加入队伍人数已达上限");
        }
        // 4. 禁止加入私有队伍
        Integer status = queryTeam.getStatus();
        TeamStatusEnum statusEnum = TeamStatusEnum.getEnumByValue(status);
        if (statusEnum == null) {
            statusEnum = TeamStatusEnum.PUBLIC;
        }
        if (statusEnum.equals(TeamStatusEnum.PRIVATE)) {
            throw new BusinessException(ErrorCode.NO_AUTH, "不能加入私有队伍");
        }
        // 5. 如果加入的队伍是加密的，必须密码校验
        if (statusEnum.equals(TeamStatusEnum.SECRET)) {
            if (StringUtils.isBlank(teamJoinRequest.getPassword())) {
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "加密队伍未输入密码");
            } else {
                if (!queryTeam.getPassword().equals(teamJoinRequest.getPassword())) {
                    throw new BusinessException(ErrorCode.NO_AUTH, "密码错误");
                }
            }
        }
        // 3. 不能加入自己创建的队伍，不能重复加入已加入的队伍
        if (queryTeam.getUserId().equals(userId)) {
            throw new BusinessException(ErrorCode.NO_AUTH, "不能加入自己创建的队伍");
        }
        QueryWrapper<UserTeam> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("team_id", teamId).eq("user_id", userId);
        int count = userTeamService.count(queryWrapper);
        if (count >= 1) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "不能重复加入队伍");
        }

        // 6. 新增队伍-用户关联表信息
        UserTeam userTeam = new UserTeam();
        userTeam.setTeamId(teamId);
        userTeam.setUserId(loginUser.getId());
        userTeam.setJoinTime(new Date());
        return userTeamService.save(userTeam);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean quitTeam(TeamQuitRequest teamQuitRequest, User loginUser) {
        boolean isQuit = false;
        // 1. 校验请求参数 controller已判空
        Long teamId = teamQuitRequest.getTeamId();
        if (teamId == null || teamId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        Long userId = loginUser.getId();
        // 2. 校验队伍是否存在
        Team team = this.getById(teamId);
        if (team == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "退出队伍不存在");
        }
        // 3. 校验我是否已加入队伍
        QueryWrapper<UserTeam> userTeamQueryWrapper = new QueryWrapper<>();
        userTeamQueryWrapper.eq("user_id", userId).eq("team_id", teamId);
        UserTeam userTeam = userTeamService.getOne(userTeamQueryWrapper);
        if (userTeam == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "用户未加入该队伍");
        }
        // 4. 如果队伍
        //    1. 只剩一人，队伍解散
        long teamUserCount = countTeamUserByTeamId(teamId);
        if (teamUserCount == 1) {
            boolean removedFromUserTeam = userTeamService.remove(userTeamQueryWrapper);
            boolean removedFromTeam = this.removeById(teamId);
            // 同时失败才抛异常
            if (!removedFromUserTeam || !removedFromTeam) {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR, "删除失败");
            }
            isQuit = true;
        } else if (teamUserCount > 1) {
        //    2. 还有其他人
        //       1. 队长退出，将队长转移给第二早加入队伍的用户
            if (userId.equals(team.getUserId())) {
                List<UserTeam> userTeamList = userTeamService.lambdaQuery().eq(UserTeam::getTeamId, teamId).orderByAsc(UserTeam::getJoinTime).list();
                UserTeam newUserTeam = userTeamList.get(1);
                Long newUserId = newUserTeam.getUserId();
                userTeamQueryWrapper = new QueryWrapper<>();
                userTeamQueryWrapper.eq("team_id", teamId).eq("user_id", userId);
                isQuit = userTeamService.remove(userTeamQueryWrapper);
                if (!isQuit) {
                    throw new BusinessException(ErrorCode.SYSTEM_ERROR, "队长退出失败");
                }
                UpdateWrapper<Team> updateTeamWrapper = new UpdateWrapper<>();
                updateTeamWrapper.eq("id", teamId).set("user_id", newUserId);
                boolean updated = this.update(updateTeamWrapper);
                if (!updated) {
                    throw new BusinessException(ErrorCode.SYSTEM_ERROR, "更新失败");
                }
                return isQuit;
            }
        //       2. 非队长，自己退出
            userTeamQueryWrapper = new QueryWrapper<>();
            userTeamQueryWrapper.eq("user_id", userId).eq("team_id", teamId);
            isQuit = userTeamService.remove(userTeamQueryWrapper);
            if (!isQuit) {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR, "退出失败");
            }
        }
        return isQuit;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean disbandTeam(TeamDisbandRequest teamDisbandRequest, User loginUser) {
        Long teamId = teamDisbandRequest.getTeamId();
        if (teamId == null || teamId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        QueryWrapper<Team> teamQueryWrapper = new QueryWrapper<>();
        teamQueryWrapper.eq("id", teamId);
        Team team = this.getOne(teamQueryWrapper);
        if (team == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "解散队伍不存在");
        }
        // TODO 管理员也可以解散队伍？
        Long userId = loginUser.getId();
        if (!userId.equals(team.getUserId())) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "不是队长，不允许解散");
        }
        QueryWrapper<UserTeam> userTeamWrapper = new QueryWrapper<>();
        userTeamWrapper.eq("team_id", teamId);
        boolean removed = userTeamService.remove(userTeamWrapper);
        if (!removed) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "用户队伍信息删除失败");
        }
        boolean result = this.removeById(teamId);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "队伍删除失败");
        }
        return result;
    }

    @Override
    public TeamVO getTeamDetailById(Long teamId, User loginUser) {
        // 校验队伍是否存在
        if  (teamId == null || teamId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        QueryWrapper<Team> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", teamId);
        Team team = this.getOne(queryWrapper);
        if (team == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "队伍不存在");
        }
        // 查询关联信息获取队伍成员信息
        QueryWrapper<UserTeam> userTeamWrapper = new QueryWrapper<>();
        userTeamWrapper.eq("team_id", teamId);
        TeamVO teamVO = new TeamVO();
        BeanUtils.copyProperties(team, teamVO);
        ArrayList<UserVO> userVOS = new ArrayList<>();
        for (UserTeam userTeam : userTeamService.list(userTeamWrapper)) {
            Long userId = userTeam.getUserId();
            User user = userService.getById(userId);
            UserVO userVO = new UserVO();
            BeanUtils.copyProperties(user, userVO);
            // 队长应该将队长信息传入
            if (userId.equals(team.getUserId())) {
                teamVO.setCreateUser(userVO);
                continue;
            }
            userVOS.add(userVO);
        }
        teamVO.setUserList(userVOS);
        return teamVO;
    }

    /**
     * 获取当前队伍人数
     * @param teamId
     * @return
     */
    private long countTeamUserByTeamId(long teamId) {
        QueryWrapper<UserTeam> queryWrapper = new QueryWrapper<UserTeam>().eq("team_id", teamId);
        return userTeamService.count(queryWrapper);
    }

    /**
     * 获取当前用户加入的队伍数
     * @param userId
     * @return
     */
    private long countJoinedTeamsByUserId(long userId) {
        QueryWrapper<UserTeam> queryWrapper = new QueryWrapper<UserTeam>().eq("user_id", userId);
        return userTeamService.count(queryWrapper);
    }
}
