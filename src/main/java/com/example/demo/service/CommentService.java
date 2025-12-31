package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.domain.Comment;
import com.example.demo.mapper.CommentMapper;

@Service
public class CommentService {
	private final CommentMapper commentMapper;
	public CommentService(CommentMapper commentMapper) {
		this.commentMapper = commentMapper;
	}
	public List<Comment> getComment(int bid) {
		return commentMapper.findCmt(bid);
	}
	public Comment getCommentId(int cid) {
		return commentMapper.findCid(cid);
	}
	public void writeComment(Comment comment) {
		commentMapper.WriteCmt(comment);
	}
	public void deleteComment(int cid) {
		commentMapper.DeleteCmt(cid);
	}
}
