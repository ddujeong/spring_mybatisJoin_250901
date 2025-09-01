package com.ddu.mybatis.controller;


import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ddu.mybatis.dao.OrderDao;

@Controller
public class JoinController {
	
	@Autowired
	private SqlSession sqlSession; // DI(의존성 자동 주입)
	
	@RequestMapping(value = "/orderList")
	public String orderList(HttpServletRequest request, Model model) {
		OrderDao oDao = sqlSession.getMapper(OrderDao.class);
		
		model.addAttribute("orderList" , oDao.orderListDao());
		
		return"orderList";
	}
	@RequestMapping(value = "/userList")
	public String userList(HttpServletRequest request, Model model) {
		OrderDao oDao = sqlSession.getMapper(OrderDao.class);
		
		model.addAttribute("userList" ,oDao.userListDao() ) ;
		
		return"userList";
	}
}
