package com.example.basic.chap05;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("memoService")
public class MemoServiceImpl implements MemoService {

    @Autowired
    private MemoMapper memoMapper;

    @Override
    public void memoRegist(MemoVO vo) {
        memoMapper.memoRegist(vo);
    }

    @Override
    public List<MemoVO> memoList() {
        return memoMapper.memoList();
    }
}
