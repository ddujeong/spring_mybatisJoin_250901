package com.ddu.mybatis.dao;

import java.util.List;

import com.ddu.mybatis.dto.OrderDto;
import com.ddu.mybatis.dto.UserDto;
import com.ddu.mybatis.dto.UserIdInfoDto;
import com.ddu.mybatis.dto.UserInfoDto;

public interface OrderDao {

	public List<OrderDto> orderListDao();
	// 모든 주문 리스트 가져오기

	public List<UserDto> userListDao();
	// 모든 회원 리스트 가져오기
	
	public UserDto userSearchDao(String userid);
	// 특정 유저 아이디로 회원 가져오기
	
	public UserIdInfoDto userInfoDao(String userid);
	// 유저 아이디로 회원 정보 가져오기
	
	public UserDto userInfoMapDao(String userid);
	// userInfoDao -> spring 프레임 워크 형식으로 수정
	
	public UserDto userOrderListDao(String userid);
	// 특정 유저(1명만)의 주문 리스트 가져오기 -> spring 프레임 워크 형식으로 수정
	
	public List<UserDto> allUserOrderListDao();
	// 모든유저의 주문 리스트 가져오기 -> spring 프레임 워크 형식으로 수정
}
