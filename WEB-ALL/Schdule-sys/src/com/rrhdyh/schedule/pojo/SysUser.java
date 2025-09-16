package com.rrhdyh.schedule.pojo;

import lombok.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * 实体类名与表名对应
 * 实体类属性名与表格的列名对应
 * 每个属性私有
 * 每个属性有get和set
 * 必须有无参构造器
 * 实体类要可以序列化
 * 重写hashcode和equals方法
* */
/**
 *使用Lombok帮助我们生成这些内容
 * getter setter全参构造无参构造equals hashcode
 * Lombok使用步骤
 * 1检查idea是否已经安装了Lombok插件
 * 2检查是否勾选了enable annotation processing3在实体类上添加注解
 */
@AllArgsConstructor//添加了全参构造
@NoArgsConstructor
@Data//getter setter equals hashcode
public class SysUser implements Serializable {
    private Integer uid;
    private String username;
    private String userPwd;

}
