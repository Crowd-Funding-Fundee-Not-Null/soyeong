package com.fundee.dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fundee.dto.FundeeDTO;
import com.fundee.mapper.FundeeMapper;

@Service("fundeeDAO")
public class FundeeDAO {

	@Autowired
	FundeeMapper fundeeMapper;
	
	//상품번호 최댓값 불러오는 메소드
	public int maxNum() throws Exception {
		return fundeeMapper.maxNum();
	}
	
	public void insertData(FundeeDTO dto) throws Exception {
		fundeeMapper.insertData(dto);
	}
	
	// getDataCount 메소드에 검색 매개변수 추가
	public int getDataCount(String searchKey, String searchValue) throws Exception {
		return fundeeMapper.getDataCount(searchKey, searchValue);
	}
	
	// getLists 메소드에 검색 매개변수 추가
	public List<FundeeDTO> getLists(int start, int end, String searchKey, String searchValue) throws Exception {
		return fundeeMapper.getLists(start, end, searchKey, searchValue);
	}
	
	// 상세 조회 메소드 (반환 타입 수정)
	public FundeeDTO getReadData(int posts_Num) throws Exception {
		return fundeeMapper.getReadData(posts_Num);
	}
	//조회수 증가 메소드
	public void updateHitCount(int posts_Num) throws Exception {
		fundeeMapper.updateHitCount(posts_Num);
	}
	//상품 수정 메소드
	public void updateData(FundeeDTO dto) throws Exception {
		fundeeMapper.updateData(dto);
	}
	//상품 삭제 메소드
	public void deleteData(int posts_Num) throws Exception {
		fundeeMapper.deleteData(posts_Num);
	}
}