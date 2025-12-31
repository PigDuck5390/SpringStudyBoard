package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.domain.BoardFile;
import com.example.demo.mapper.BoardFileMapper;

@Service
public class BoardFileService {
	private final BoardFileMapper boardFileMapper;
	
	public BoardFileService(BoardFileMapper boardFileMapper) {
		this.boardFileMapper = boardFileMapper;
	}
	public void saveFile(BoardFile file) {
		boardFileMapper.saveFile(file);
	}
	public List<BoardFile> getFiles(int bid){
		return boardFileMapper.findByBid(bid);
	}
}
