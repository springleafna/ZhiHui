CREATE DATABASE IF NOT EXISTS zhi_hui;

-- 用户表
CREATE TABLE tb_user (
    user_id BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '加密密码',
    email VARCHAR(100) UNIQUE COMMENT '邮箱(唯一)',
    phone VARCHAR(20) UNIQUE COMMENT '手机号(唯一)',
    avatar_url VARCHAR(255) COMMENT '头像URL',
    account_status TINYINT NOT NULL DEFAULT 1 COMMENT '账号状态(0:禁用 1:正常)',
    -- 时间追踪
    last_login_time DATETIME COMMENT '最后登录时间',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT(1) NOT NULL DEFAULT 0 COMMENT '软删除标记(0:正常 1:已删除)',
    -- 索引优化
    INDEX idx_email (email),
    INDEX idx_phone (phone),
    INDEX idx_status (account_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 四象限任务主表
create table tb_quadrant_task
(
    quadrant_task_id int auto_increment comment '象限任务ID'
        primary key,
    user_id          int                                not null comment '所属用户ID',
    title            varchar(200)                       not null comment '任务标题',
    description      text                               null comment '任务描述',
    quadrant_type    tinyint                            not null comment '象限类型(1:紧急重要 2:紧急不重要 3:不紧急重要 4:不紧急不重要)',
    due_date         date                               null comment '截止日期',
    completed        tinyint  default 0                 null comment '完成状态(0:未完成 1:已完成)',
    create_time      datetime default CURRENT_TIMESTAMP null comment '创建时间',
    update_time      datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    deleted          tinyint  default 0                 null comment '删除标记(0:正常 1:删除)',
    task_type        smallint default 0                 not null comment '0/每日任务，1/长期任务',
    task_id          int                                null comment '每日任务/长期任务Id'
)
    comment '四象限任务表';

create index idx_due_date
    on tb_quadrant_task (due_date);

create index idx_user_quadrant
    on tb_quadrant_task (user_id, quadrant_type);

-- 每日任务主表
CREATE TABLE tb_daily_task (
    daily_task_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '每日任务ID',
    user_id INT NOT NULL COMMENT '所属用户ID',
    task_date DATE NOT NULL COMMENT '任务日期',
    title VARCHAR(200) NOT NULL COMMENT '任务标题',
    description TEXT COMMENT '任务描述',
    start_time TIME COMMENT '开始时间',
    end_time TIME COMMENT '结束时间',
    completed TINYINT DEFAULT 0 COMMENT '完成状态(0:未完成 1:已完成)',
    priority TINYINT DEFAULT 0 COMMENT '优先级(0:低 1:中 2:高)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
    INDEX idx_user_date (user_id, task_date),
    INDEX idx_time_range (start_time, end_time)
) ENGINE=InnoDB CHARSET=utf8mb4 COMMENT='每日计划表';

-- 长期任务组表（存储任务组信息）
CREATE TABLE tb_group_task (
    group_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '任务组ID',
    group_name VARCHAR(100) NOT NULL COMMENT '组名称',
    user_id INT NOT NULL COMMENT '所属用户ID',
    sort_order INT DEFAULT 0 COMMENT '排序序号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
    INDEX idx_creator (user_id)
) ENGINE=InnoDB CHARSET=utf8mb4 COMMENT='长期任务组表';

-- 长期任务类别表（存储任务分类信息）
CREATE TABLE tb_category_task (
    category_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '任务类ID',
    group_id INT NOT NULL COMMENT '所属任务组ID',
    category_name VARCHAR(100) NOT NULL COMMENT '分类名称',
    sort_order INT DEFAULT 0 COMMENT '排序序号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
    INDEX idx_group (group_id),
    INDEX idx_sort (sort_order)
) ENGINE=InnoDB CHARSET=utf8mb4 COMMENT='长期任务分类表';

-- 长期任务表（存储具体任务信息）
create table tb_long_term_task
(
    long_term_task_id int auto_increment comment '任务ID'
        primary key,
    category_id       int                                not null comment '所属任务类ID',
    task_name         varchar(200)                       not null comment '任务名称',
    description       text                               null comment '任务描述',
    due_date          datetime                           null comment '截止时间',
    priority          tinyint  default 0                 null comment '优先级(0:低 1:中 2:高)',
    completed         tinyint  default 0                 null comment '完成状态(0:未完成 1:已完成)',
    sort_order        int      default 0                 null comment '排序序号',
    create_time       datetime default CURRENT_TIMESTAMP null comment '创建时间',
    update_time       datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    deleted           tinyint  default 0                 null comment '删除标记(0:正常 1:删除)',
    user_id           bigint                             null comment '用户Id'
)
    comment '长期任务表';

create index idx_category
    on tb_long_term_task (category_id);

create index idx_due_date
    on tb_long_term_task (due_date);

create index idx_priority
    on tb_long_term_task (priority);

-- 便签表
CREATE TABLE tb_memo (
     memo_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '便签ID',
     user_id INT NOT NULL COMMENT '所属用户ID',
     title VARCHAR(200) COMMENT '便签标题',
     content TEXT NOT NULL COMMENT '便签内容',
     color VARCHAR(20) DEFAULT '#FFFFFF' COMMENT '便签颜色',
     pinned TINYINT DEFAULT 0 COMMENT '是否置顶(0:否 1:是)',
     create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
     update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
     deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
     INDEX idx_user (user_id),
     INDEX idx_pinned (pinned)
) ENGINE=InnoDB CHARSET=utf8mb4 COMMENT='便签表';

-- 个人笔记表
CREATE TABLE tb_note (
    note_id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '笔记ID',
    user_id BIGINT NOT NULL COMMENT '所属用户ID',
    note_category_id BIGINT COMMENT '所属分类ID',
    title VARCHAR(100) NOT NULL COMMENT '笔记标题',
    content LONGTEXT COMMENT '笔记内容(Markdown格式)',
    status TINYINT DEFAULT 1 COMMENT '状态(0:草稿 1:已发布 2:私密)',
    top_flag TINYINT DEFAULT 0 COMMENT '是否置顶(0:否 1:是)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
    INDEX idx_user_id (user_id),
    INDEX idx_category_id (note_category_id),
    INDEX idx_user_status (user_id, status),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='个人笔记表';

-- 笔记分类表
CREATE TABLE tb_note_category (
    note_category_id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
    user_id BIGINT NOT NULL COMMENT '所属用户ID',
    category_name VARCHAR(50) NOT NULL COMMENT '分类名称',
    default_flag TINYINT DEFAULT 0 COMMENT '是否默认分类(0:否 1:是)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
    INDEX idx_user_id (user_id),
    UNIQUE KEY uk_user_category_name (user_id, category_name) COMMENT '同一用户下分类名称唯一'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='个人笔记分类表';
