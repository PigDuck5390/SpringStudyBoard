package com.example.demo.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Board {
	private int bid;
	private String title;
	private String text;
	private String id;
	private LocalDateTime createdAt;
	
	
	
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public String getCreatedAtStr() {
	    if (createdAt == null) return "";
	    return createdAt.format(
	        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
	    );
	}

	
	
}
