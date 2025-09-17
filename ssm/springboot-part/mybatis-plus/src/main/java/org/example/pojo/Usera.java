package org.example.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
public class Userr {
    @TableId("id")
    private Long id;
    private String username;
    private Integer age;
    private String email;

}

