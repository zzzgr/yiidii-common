package cn.yiidii.demo.mapper;

import cn.yiidii.framework.core.mapper.BaseMapperPlus;
import cn.yiidii.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapperPlus<UserMapper, User, User> {
}
