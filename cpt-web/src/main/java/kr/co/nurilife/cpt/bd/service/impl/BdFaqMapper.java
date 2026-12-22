package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdFaqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdFaqMapper.java
 * @Description : 자주묻는질문 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     정수진         최초생성
 * @ 2020.08.22     한승우         CSR-2020-0457 예외처리 보완
 * @ 2020.08.25     강민호         CSR-2020-0410 권한 체크 추가
 * @ 2021.03.25     김성훈         CSR-2021-0599 정렬순서 변경
 * @ 2021.04.25     임재현         CSR-2021-0017 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdFaqMapper")
public interface BdFaqMapper {

	/** 자주묻는질문 등록 */
	void registBdFaq(BdFaqVO vo) throws Exception;

	/** 자주묻는질문 수정 */
	void modifyBdFaq(BdFaqVO vo) throws Exception;

	/** 자주묻는질문 삭제 */
	void removeBdFaq(BdFaqVO vo) throws Exception;

	/** 자주묻는질문 상세조회 */
	BdFaqVO retrieveBdFaq(BdFaqVO vo) throws Exception;

	/** 자주묻는질문 목록조회 */
	List<?> retrieveBdFaqList(CmmDefaultVO searchVO) throws Exception;

	/** 자주묻는질문 목록 건수 */
	int retrieveBdFaqListCnt(CmmDefaultVO searchVO);

}
