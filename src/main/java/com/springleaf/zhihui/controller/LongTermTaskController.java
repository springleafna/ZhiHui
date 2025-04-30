package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.service.LongTermTaskService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/longTermTask")
public class LongTermTaskController {

    @Resource
    private LongTermTaskService longTermTaskService;
}
