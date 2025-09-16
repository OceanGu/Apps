package com.rrhdyh.headline.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class NewsUser implements Serializable {
   private Integer uid;
   private String username;
   private String uerPwd;
   private String nickNmae;
}
