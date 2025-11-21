package com.example.partner_matcher.model.domain.vo;

import lombok.Data;

import java.util.Date;

@Data
public class UserVO {

    /**
     * 主键
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 性别
     */
    private Integer gender;

    /**
     * 电话
     */
    private String telephone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 用户状态  0-正常 1-异常
     */
    private Integer userStatus;

    /**
     * 用户角色  0-用户 1-管理员
     */
    private Integer userRole;

    /**
     * 头像url
     */
    private String avatarUrl;

    /**
     * 邀请码
     */
    private String invitedCode;

    /**
     * 标签
     */
    private String tags;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
