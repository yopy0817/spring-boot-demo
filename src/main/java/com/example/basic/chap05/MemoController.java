package com.example.basic.chap05;

/*
1. 화면 띄우기
2. 화면에서 요청 받기
3. 서비스영역 연결
4. 마이바이트 연결
*/

import oracle.jdbc.proxy.annotation.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/chap05")
public class MemoController {

    @Autowired
    @Qualifier("memoService")
    private MemoService memoService;


    @GetMapping("/memoList")
    public String memoList(Model model){
        //조회
        List<MemoVO> list = memoService.memoList();
        model.addAttribute("x", list );

        return "chap05/memoList";
    }

    @GetMapping("/memoWrite")
    public String memoWrite(){
        return "chap05/memoWrite";
    }

    @PostMapping("/memoRegist")
    public String memoRegist(MemoVO vo) {

        memoService.memoRegist(vo);

        return "redirect:/chap05/memoList";
    }

}




