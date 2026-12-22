package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdFaqDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdFaqDaySumMapper.java
 * @Description : 자주묻는질문 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     이정민         최초생성
 * @ 2022.09.06     윤태식         CSR-2022-0170 정렬순서 변경
 * @ 2024.06.08     정수진         CSR-2024-0450 상품 개정 반영
 * @ 2024.10.04     신미경         CSR-2024-0222 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdFaqDaySumMapper")
public interface BdFaqDaySumMapper {

	/** 자주묻는질문 일집계 등록 */
	void registBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/** 자주묻는질문 일집계 수정 */
	void modifyBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/** 자주묻는질문 일집계 삭제 */
	void removeBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/** 자주묻는질문 일집계 상세조회 */
	BdFaqDaySumVO retrieveBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/** 자주묻는질문 일집계 목록조회 */
	List<?> retrieveBdFaqDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 자주묻는질문 일집계 목록 건수 */
	int retrieveBdFaqDaySumListCnt(CmmDefaultVO searchVO);

}
