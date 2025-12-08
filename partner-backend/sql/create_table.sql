create schema if not exists partner_matcher;

create table partner_matcher.user
(
    id            bigint auto_increment comment '主键'
        primary key,
    username      varchar(16)                        null comment '用户名',
    user_account  varchar(128)                       not null comment '账号',
    user_password varchar(128)                       not null comment '密码',
    gender        tinyint                            null comment '性别',
    telephone     varchar(32)                        null comment '电话',
    email         varchar(128)                       null comment '邮箱',
    user_status   smallint default 0                 not null comment '用户状态  0-正常 1-异常',
    user_role     smallint default 0                 not null comment '用户角色  0-用户 1-管理员',
    avatar_url    varchar(512)                       null comment '头像url',
    invited_code  varchar(16)                        null comment '邀请码',
    tags          varchar(1024)                      null comment '标签',
    create_time   datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    update_time   datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    is_deleted    tinyint  default 0                 not null comment '是否删除  0-未删除 1-已删除'
)
    comment '用户表';

create table partner_matcher.tag
(
    id          bigint auto_increment comment '主键'
        primary key,
    tag_name    varchar(256)                       not null comment '标签名',
    user_id     bigint                             null comment '用户id',
    parent_id   bigint                             null comment '父标签id',
    is_parent   tinyint                            not null comment '是否为父标签  0-不是 1-是',
    create_time datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    update_time datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    is_deleted  tinyint  default 0                 not null comment '是否删除  0-未删除 1-已删除',
    constraint uk_tag_name
        unique (tag_name)
)
    comment '标签表';

create index idx_user_id
    on partner_matcher.tag (user_id);

create table partner_matcher.team
(
    id          bigint auto_increment
        primary key,
    name        varchar(20)                        not null comment '队伍名称',
    description varchar(256)                       null comment '队伍介绍',
    max_num     int      default 1                 not null comment '最大人数',
    expire_time datetime                           null comment '过期时间',
    user_id     bigint                             not null comment '用户id',
    status      int      default 0                 not null comment '0-公开 1-私有 2-加密',
    password    varchar(16)                        null comment '密码',
    create_time datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    update_time datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    is_deleted  tinyint  default 0                 not null comment '是否删除  0-未删除 1-已删除'
)
    comment '队伍表';


create table partner_matcher.user_team
(
    id          bigint auto_increment comment '主键'
        primary key,
    user_id     bigint                             not null comment '用户id',
    team_id     bigint                             not null comment '队伍id',
    join_time   datetime                           null comment '加入时间',
    create_time datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    update_time datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    is_deleted  tinyint  default 0                 not null comment '是否删除  0-未删除 1-已删除'
)
    comment '用户-队伍关系表';

