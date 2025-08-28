package com.letters.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.letters.domain.LetterDTO;
import com.letters.mapper.LetterMapper;

@Controller
public class LetterController {
	
	@Autowired
	private  LetterMapper   letterMapper;
	
	@RequestMapping("/Letters/List")
	public  String  list( Model model ) {
		
		List<LetterDTO>  letterList   = letterMapper.getLetterList();
		System.out.println( letterList );
		
		//                 key(jstl)   value
		model.addAttribute("letterList", letterList);   
		
		return "letters/list";
		// src/main/webapp/WEB-INF/views/menus/list.jsp  
	}
	
	@RequestMapping("/letters/WriteForm")
	public  String  writeForm() {
		return "letters/write";
	}
	
	@RequestMapping("/Letters/WriteForm2")
	public  String  writeForn2() {
		return "letters/write2";
	}
	
	@RequestMapping("/Letters/Write")
	public  String  write( LetterDTO letterDTO, Model model ) {
		
		letterMapper.insertLetter( letterDTO );
		
		/*
		List<MenuDTO> menuList = menuMapper.getMenuList();		
		model.addAttribute("menuList", menuList);		
		return "menus/list";   // rd.forward(request, response)
		*/
		return   "redirect:/Menus/List"; // response.sendRedirect()
	}
	
	@RequestMapping("/Letters/Write2")
	public   String   write2( LetterDTO letterDTO ) {
		// menu_name 만 넘어온
		System.out.println( letterDTO );
		
		// 메뉴 추가
		letterMapper.insertLetter2( letterDTO );		
		
		return  "redirect:/Letters/List";
	}
	
	// http://localhost:9090/Menus/Delete?menu_id=MENU01
	@RequestMapping("/Letters/Delete")
	public  String  delete( LetterDTO letterDTO  ) {
		
		// System.out.println( menuDTO );
		letterMapper.deleteLetter( letterDTO  );
		
		return  "redirect:/Letters/List";
	}
	
	// http://localhost:9090/Menus/UpdateForm?menu_id=MENU08
	@RequestMapping("/Letters/UpdateForm")
	public  String   updateForm( LetterDTO letterDTO, Model model   ) {
		
		// 넘어온 정보(?menu_id=MENU08)확인
		// MenuDTO [menu_id=MENU02, menu_name=null, menu_seq=0]
		System.out.println("남어온 정보:" + letterDTO );
		
		// 넘어온 정보로 수정할 정보를 조회
		LetterDTO  letter = letterMapper.getLetter( letterDTO );
		System.out.println( "조회한 정보:" +  letter );
		
		// 조회한 정보를 update.jsp 에 넘긴다
		model.addAttribute("letter", letter);
		
		return  "letters/update";  // menus/update.jsp
	}
	
	// http://localhost:9090/Menus/Update
	@RequestMapping("/Letters/Update")
	public  String   update( LetterDTO  letterDTO ) {
		// 넘어온 정보확인
		System.out.println("넘어온 정보:" + letterDTO );
		
		// 수정하러 가기
		letterMapper.update( letterDTO );		
		
		return "redirect:/Letters/List";
	}
	
	
}




