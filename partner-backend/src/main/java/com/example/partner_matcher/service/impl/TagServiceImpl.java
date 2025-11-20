package com.example.partner_matcher.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.partner_matcher.model.domain.Tag;
import com.example.partner_matcher.service.TagService;
import com.example.partner_matcher.mapper.TagMapper;
import org.springframework.stereotype.Service;

/**
* @author yang
* @description 针对表【tag(标签表)】的数据库操作Service实现
* @createDate 2025-11-20 20:40:06
*/
@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag>
    implements TagService{

}




