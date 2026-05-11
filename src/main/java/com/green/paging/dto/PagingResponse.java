package com.green.paging.dto;

import java.util.ArrayList;
import java.util.List;

import com.green.board.dto.BoardDto;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class PagingResponse<T> {
	// 페이징된 실제 자료의 모음 : 10개
	private List<T> list = new ArrayList<>();
	
	// 페이지와 관련된 변수들의 모임
	private Pagenation pagenation;

	public PagingResponse(List<T> list, Pagenation pagenation) {
		this.list = list;
		this.pagenation = pagenation;
	}
	
	
}
