package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.domain.Comment;
import com.example.demo.domain.User;
import com.example.demo.service.CommentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CommentController {
	private final CommentService commentService;
	public CommentController(CommentService commentService) {
		this.commentService = commentService;
	}
	@PostMapping("/comment/write")
	public String cmtWrite(Comment comment, HttpSession session) {
		User loginUser = (User) session.getAttribute("user");
		if(loginUser == null) {
			return "redirect:/login";
		}
		comment.setId(loginUser.getId());
		commentService.writeComment(comment);
		return "redirect:/board/detail?bid=" + comment.getBid();
	}
	
	@PostMapping("/comment/delete")
	public String cmtDelete(
			@RequestParam int cid, 
			@RequestParam int bid, 
			HttpSession session) {
		
		User loginUser = (User) session.getAttribute("user");
	    if (loginUser == null) {
	        return "redirect:/login";
	    }
	    Comment comment = commentService.getCommentId(cid);
	    if(comment == null) {
	    	return "redirect:/board/detail?bid=" + bid;
	    }
	    if (!comment.getId().equals(loginUser.getId())) {
	        return "redirect:/board/detail?bid=" + bid;
	    }
		commentService.deleteComment(cid);
		return "redirect:/board/detail?bid=" + bid;
	}
}	
