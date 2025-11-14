package com.example.basic.chap05;

import java.util.List;

public interface MemoService {
    void memoRegist(MemoVO vo);
    List<MemoVO> memoList();
}
