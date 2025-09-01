package com.ddu.mybatis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserIdInfoDto {
	
	private String userid;
	private String username;
	
	private String useraddr;
	private String userphone;
}
