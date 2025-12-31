package com.example.demo.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.example.demo.domain.Comment;

@Mapper
public interface CommentMapper {
	List<Comment> findCmt(int bid);
	Comment findCid(int cid);
	void WriteCmt(Comment comment);
	void DeleteCmt(int cid);
}
