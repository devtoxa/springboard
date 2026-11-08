package com.example.springboard.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageDTO {
	private int totPage;
	private int blockPage; // 이전 다음 사이에 보여줄 페이지 블락 수
	private int startPage;
	private int endPage;
	private int currentPage;
	private String searchField;
	private String searchWord;
	public PageDTO(int count, int currentPage, int pageSize) { // count = 37, pageSize=5
		totPage = count / pageSize + (count % pageSize == 0 ? 0 : 1); // 37/5+1
		blockPage = 3;// [이전] 7 8 9 [다음]
		startPage = ((currentPage - 1) / blockPage) * blockPage + 1; // 7
		endPage = startPage + blockPage - 1; // 9
		if (totPage < endPage) { // end page : 8
			endPage = totPage;
		}
		setStartPage(startPage);
		setEndPage(endPage);
		setBlockPage(blockPage);
		setCurrentPage(currentPage);
	}
}
