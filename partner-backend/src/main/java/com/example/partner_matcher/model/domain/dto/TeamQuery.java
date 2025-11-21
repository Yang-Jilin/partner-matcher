package com.example.partner_matcher.model.domain.dto;

import lombok.Data;

import java.util.Date;

@Data
public class TeamQuery {

    private Long id;

    /**
     * 队伍名称
     */
    private String name;

    /**
     * 队伍介绍
     */
    private String description;

    /**
     * 搜索关键词（同时对队伍名称和描述搜索）
     */
    private String searchText;

    /**
     * 最大人数
     */
    private Integer maxNum;

    /**
     * 过期时间
     */
    private Date expireTime;

    /**
     * 用户id（队长）
     */
    private Long userId;

    /**
     * 0-公开 1-私有 2-加密
     */
    private Integer status;

    /**
     * 分页查询-当前页
     */
    private int pageNum;

    /**
     * 分页查询-每页数量
     */
    private int pageSize;
}
