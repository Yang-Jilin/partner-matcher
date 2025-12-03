package com.example.partner_matcher.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.partner_matcher.common.BaseResponse;
import com.example.partner_matcher.model.domain.User;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* @author yang
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2025-11-20 20:44:05
*/
public interface UserService extends IService<User> {

    BaseResponse<Long> userRegister(String userAccount, String userPassword, String checkPassword, String invitedCode);

    BaseResponse<User> userLogin(String userAccount, String userPassword, HttpServletRequest request);

    User getSafetyUser(User originalUser);

    BaseResponse<Integer> userLogout(HttpServletRequest request);

    List<User> searchUsersByTagsBySQl(List<String> tagNameList);

    List<User> searchUsersByTags(List<String> tagNameList);

    Boolean updateUser(User user, User loginUser);

    User getLoginUser(HttpServletRequest request);

    List<User> recommendUsers(List<String> tagNameList);

    boolean isAdmin(HttpServletRequest request);

    boolean isAdmin(User loginUser);

    List<User> matchUsers(long num, User loginUser);
}
