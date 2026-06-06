package cn.yiidii.demo.entity;

import cn.yiidii.framework.core.domain.SuperEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class User extends SuperEntity<Integer> {
    private String username;
}
