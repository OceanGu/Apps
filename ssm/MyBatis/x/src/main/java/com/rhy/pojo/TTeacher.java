package com.rhy.pojo;

import java.io.Serializable;
import lombok.Data;

/**
 * @TableName t_teacher
 */
@Data
public class TTeacher implements Serializable {
    private String tId;

    private String tName;

    private static final long serialVersionUID = 1L;
}