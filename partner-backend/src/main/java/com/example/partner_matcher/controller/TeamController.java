package com.example.partner_matcher.controller;

import com.example.partner_matcher.common.BaseResponse;
import com.example.partner_matcher.common.ErrorCode;
import com.example.partner_matcher.common.ResultUtils;
import com.example.partner_matcher.exception.BusinessException;
import com.example.partner_matcher.model.domain.Team;
import com.example.partner_matcher.model.domain.User;
import com.example.partner_matcher.model.domain.request.*;
import com.example.partner_matcher.model.domain.vo.TeamUserVO;
import com.example.partner_matcher.model.domain.dto.TeamQuery;
import com.example.partner_matcher.model.domain.vo.TeamVO;
import com.example.partner_matcher.service.TeamService;
import com.example.partner_matcher.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/team")
@CrossOrigin(origins = {"https://partner-matcher.netlify.app", "http://localhost:5173"}, allowCredentials = "true")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @Autowired
    private UserService userService;

    @GetMapping("/detail")
    BaseResponse<TeamVO> getTeamDetailById(@RequestParam Long teamId, HttpServletRequest request) {
        if (teamId == null || teamId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.NO_AUTH, "用户未登录");
        }
        TeamVO teamVO = teamService.getTeamDetailById(teamId, loginUser);
        return ResultUtils.success(teamVO);
    }

    @PostMapping("/create")
    BaseResponse<Long> createTeam(@RequestBody TeamCreateRequest teamCreateRequest, HttpServletRequest request) {
        // 前端时间格式：yyyy-MM-dd HH:mm:ss
        // 1. 请求参数是否为空
        if (teamCreateRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请求参数为空");
        }
        //   2. 是否登录，未登录不允许创建
        User loginUser = userService.getLoginUser(request);
        // 调用创建队伍业务接口
        Team team = new Team();
        BeanUtils.copyProperties(teamCreateRequest, team);
        team.setUserId(loginUser.getId());
        long teamId = teamService.addTeam(team, loginUser);
        return ResultUtils.success(teamId);
    }

    @GetMapping("/list")
    BaseResponse<List<TeamUserVO>> listTeam(TeamQuery teamQuery, HttpServletRequest request) {
        if (teamQuery == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请求参数为空");
        }
        boolean isAdmin = userService.isAdmin(request);
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.NO_AUTH, "用户未登录");
        } else {
            if (loginUser.getId().equals(teamQuery.getUserId())) {
                isAdmin = true;
            }
        }
        List<TeamUserVO> teamlist = teamService.listTeams(teamQuery, isAdmin);
        return ResultUtils.success(teamlist);
    }

    @GetMapping("/list/my-teams")
    BaseResponse<List<TeamUserVO>> listTeamByUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.NO_AUTH, "未登录");
        }
        List<TeamUserVO> teamUserVOS = teamService.listTeamsByUser(loginUser);
        return ResultUtils.success(teamUserVOS);
    }

    @PostMapping("/update")
    BaseResponse<Boolean> updateTeam(@RequestBody TeamUpdateRequest teamUpdateRequest, HttpServletRequest request) {
        if (teamUpdateRequest ==  null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请求参数为空");
        }
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "未登录");
        }
        boolean result = teamService.updateTeam(teamUpdateRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "更新失败");
        }
        return ResultUtils.success(result);
    }

    @PostMapping("/join")
    BaseResponse<Boolean> joinTeam(@RequestBody TeamJoinRequest teamJoinRequest, HttpServletRequest request) {
        if (teamJoinRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "未登录");
        }
        boolean result = teamService.joinTeam(teamJoinRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "加入失败");
        }
        return ResultUtils.success(result);
    }

    @PostMapping("/quit")
    BaseResponse<Boolean> quitTeam(@RequestBody TeamQuitRequest teamQuitRequest, HttpServletRequest request) {
        if (teamQuitRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "未登录");
        }
        boolean result = teamService.quitTeam(teamQuitRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "退出失败");
        }
        return ResultUtils.success(result);
    }

    @PostMapping("/disband")
    BaseResponse<Boolean> disbandTeam(@RequestBody TeamDisbandRequest teamDisbandRequest, HttpServletRequest request) {
        if (teamDisbandRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "未登录");
        }
        boolean result = teamService.disbandTeam(teamDisbandRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "解散失败");
        }
        return ResultUtils.success(result);
    }
}
