package com.example.demo.controller;

import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.domain.Board;
import com.example.demo.domain.BoardFile;
import com.example.demo.domain.Comment;
import com.example.demo.domain.User;
import com.example.demo.service.BoardFileService;
import com.example.demo.service.BoardService;
import com.example.demo.service.CommentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class BoardController {
	private final BoardService boardService;
	private final CommentService commentService;
	private final BoardFileService boardFileService;

	public BoardController(BoardService boardService, 
			CommentService commentService,
			BoardFileService boardFileService) {
		this.boardService = boardService;
		this.commentService = commentService;
		this.boardFileService = boardFileService;
	}
	@GetMapping("board/list")
	public String BoardList(HttpSession session, Model model) {
		List<Board> boardlist = boardService.getBoard();
		User loginUser = (User) session.getAttribute("user");
		model.addAttribute("boardlist", boardlist);
		model.addAttribute("loginUser", loginUser);
		return "BoardList";
	}
	@GetMapping("/board/detail")
	public String boardDetail(@RequestParam int bid, Model model) {
		Board boardDetail = boardService.getBoardDetail(bid);
		List<Comment> comments = commentService.getComment(bid);
		List<BoardFile> files = boardFileService.getFiles(bid);
		Board board = boardService.getBoardDetail(bid);
		DateTimeFormatter formatter =
		        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

		model.addAttribute(
		    "createdAtStr",
		    board.getCreatedAt().format(formatter)
		);
		model.addAttribute("boardDetail", boardDetail);
		model.addAttribute("comments", comments);
		model.addAttribute("files", files);
		return "BoardDetail";
	}
	@GetMapping("/board/write")
	public String boardWrite(HttpSession session) {
		User loginUser = (User) session.getAttribute("user");
		if(loginUser == null) {
			return "redirect:/login";
		}
		return "BoardWrite";
	}
	@PostMapping("/write")
	public String Write(Board board,
			@RequestParam("files") MultipartFile[] files,
			HttpSession session)throws IOException {
		
		User loginUser = (User) session.getAttribute("user");
		if(loginUser == null) {
			return "redirect:/login";
		}
		
		board.setId(loginUser.getId());
		boardService.SaveBoard(board);
		
		int bid = board.getBid();
		if(files!=null) {
			for(MultipartFile file:files) {
				if(file.isEmpty()) continue;
				String originName = file.getOriginalFilename();
				String ext= "";
				if(originName !=null && originName.contains(".")) {
					ext = originName.substring(originName.lastIndexOf("."));
				}
				String saveName = UUID.randomUUID().toString() + ext;
				
				String uploadDir = "C:/upload/";
				File saveFile = new File(uploadDir + saveName);
				file.transferTo(saveFile);
				
				BoardFile bf = new BoardFile();
				bf.setBid(bid);
				bf.setOriginName(originName);
				bf.setSaveName(saveName);
				bf.setFileType(file.getContentType());
				bf.setFilePath("/upload/" + saveName);
				
				boardFileService.saveFile(bf);
			}
		}
		return "redirect:/board/list";

	}
	@GetMapping("/board/edit")
	public String boardEdit(@RequestParam int bid, HttpSession session,
			Model model) {
		User loginUser = (User) session.getAttribute("user");
		Board board = boardService.getBoardDetail(bid);
		if(loginUser == null) {
			return "redirect:/login";
		}
		if(!board.getId().equals(loginUser.getId())) {
			return "redirect:/board/list";
		}
		model.addAttribute("board", board);
		return "BoardEdit";
	}
	@PostMapping("/board/update")
	public String boardUpdate(Board board, HttpSession session) {
		User loginUser = (User) session.getAttribute("user");
		Board origin = boardService.getBoardDetail(board.getBid());
		if(loginUser == null) {
			return "redirect:/login";
		}
		if(!origin.getId().equals(loginUser.getId())) {
			return "redirect:/board/list";
		}
		boardService.UpdateBoard(board);
		return "redirect:/board/detail?bid=" + board.getBid();
	}
	@PostMapping("/board/delete")
	public String boardDelete(@RequestParam int bid, HttpSession session) {
		User loginUser = (User) session.getAttribute("user");
		Board board = boardService.getBoardDetail(bid);
		if(loginUser == null) {
			return "redirect:/login";
		}
		if(!board.getId().equals(loginUser.getId())) {
			return "redirect:/board/list";
		}
		boardService.DeleteBoard(bid);
		return "redirect:/board/list";
	}
	@GetMapping("/ss")
	public String SS() {
		return "SS";
	}
	
}
