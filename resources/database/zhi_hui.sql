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
CREATE TABLE tb_quadrant_task (
    quadrant_task_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '象限任务ID',
    user_id INT NOT NULL COMMENT '所属用户ID',
    title VARCHAR(200) NOT NULL COMMENT '任务标题',
    description TEXT COMMENT '任务描述',
    quadrant_type TINYINT NOT NULL COMMENT '象限类型(1:紧急重要 2:紧急不重要 3:不紧急重要 4:不紧急不重要)',
    due_date DATE COMMENT '截止日期',
    completed TINYINT DEFAULT 0 COMMENT '完成状态(0:未完成 1:已完成)',
    priority TINYINT DEFAULT 0 COMMENT '优先级(0:低 1:中 2:高)',
    sort_order INT DEFAULT 0 COMMENT '排序序号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
    INDEX idx_user_quadrant (user_id, quadrant_type),
    INDEX idx_due_date (due_date)
) ENGINE=InnoDB CHARSET=utf8mb4 COMMENT='四象限任务表';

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
CREATE TABLE tb_long_term_task (
    long_term_task_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '任务ID',
    category_id INT NOT NULL COMMENT '所属任务类ID',
    task_name VARCHAR(200) NOT NULL COMMENT '任务名称',
    description TEXT COMMENT '任务描述',
    due_date DATETIME COMMENT '截止时间',
    priority TINYINT DEFAULT 0 COMMENT '优先级(0:低 1:中 2:高)',
    completed TINYINT DEFAULT 0 COMMENT '完成状态(0:未完成 1:已完成)',
    sort_order INT DEFAULT 0 COMMENT '排序序号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0:正常 1:删除)',
    INDEX idx_category (category_id),
    INDEX idx_due_date (due_date),
    INDEX idx_priority (priority)
) ENGINE=InnoDB CHARSET=utf8mb4 COMMENT='长期任务表';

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

-- 插入任务组数据
INSERT INTO tb_group_task (group_name, user_id, sort_order) VALUES
    ('工作项目', 1, 1),
    ('个人发展', 1, 2),
    ('家庭事务', 1, 3);

-- 插入任务类别数据（关联到上面插入的任务组）
INSERT INTO tb_category_task (group_id, category_name, sort_order) VALUES
        (1, '项目A', 1),
        (1, '项目B', 2),
        (2, '学习计划', 1),
        (2, '健康管理', 2),
        (3, '家庭财务', 1),
        (3, '家庭维护', 2);

-- 插入长期任务数据（关联到上面插入的任务类别）
INSERT INTO tb_long_term_task (category_id, task_name, description, due_date, priority, completed, sort_order) VALUES
-- 项目A的任务
(1, '完成需求分析', '与客户沟通并完成需求文档', '2023-12-15 18:00:00', 2, 0, 1),
(1, '设计系统架构', '设计系统整体架构和技术选型', '2023-12-20 18:00:00', 2, 0, 2),

-- 项目B的任务
(2, '开发核心模块', '完成项目B的核心功能开发', '2024-01-10 18:00:00', 1, 0, 1),
(2, '编写单元测试', '为核心模块编写单元测试', '2024-01-15 18:00:00', 1, 0, 2),

-- 学习计划的任务
(3, '学习React框架', '完成React官方教程学习', '2023-12-31 18:00:00', 1, 0, 1),
(3, '阅读《设计模式》', '每周阅读一章设计模式书籍', NULL, 0, 0, 2),

-- 健康管理的任务
(4, '每周三次健身', '保持每周至少三次的运动', NULL, 1, 0, 1),
(4, '年度体检', '预约并完成年度健康体检', '2023-12-30 12:00:00', 2, 0, 2),

-- 家庭财务的任务
(5, '制定家庭预算', '规划下一年度的家庭收支', '2023-12-25 18:00:00', 1, 0, 1),
(5, '投资组合评估', '评估当前投资组合并调整', '2024-01-05 18:00:00', 1, 0, 2),

-- 家庭维护的任务
(6, '修理漏水龙头', '联系水管工修理厨房漏水问题', '2023-12-18 18:00:00', 2, 0, 1),
(6, '整理车库', '分类整理车库物品', NULL, 0, 0, 2);