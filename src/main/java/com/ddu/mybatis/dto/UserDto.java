package com.ddu.mybatis.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	private String userid;
	private String username;
	
	private UserInfoDto userInfo; // 유저의 세부정보를 멤버변수로 선언(1:1 관계)
	private List<OrderDto> orderDtos; // 유저가 주문한 주문리스트를 멤버변수로 선언(1:N 관계)
}
