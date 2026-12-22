package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcCustNoteVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcCustNoteMapper.java
 * @Description : 고객메모 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     권혁진         최초생성
 * @ 2018.08.15     정수진         CSR-2018-0193 권한 체크 추가
 * @ 2020.12.04     서준호         CSR-2020-0468 차세대 전환 대응
 * @ 2023.04.13     황보람         CSR-2023-0502 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acCustNoteMapper")
public interface AcCustNoteMapper {

	/** 고객메모 등록 */
	void registAcCustNote(AcCustNoteVO vo) throws Exception;

	/** 고객메모 수정 */
	void modifyAcCustNote(AcCustNoteVO vo) throws Exception;

	/** 고객메모 삭제 */
	void removeAcCustNote(AcCustNoteVO vo) throws Exception;

	/** 고객메모 상세조회 */
	AcCustNoteVO retrieveAcCustNote(AcCustNoteVO vo) throws Exception;

	/** 고객메모 목록조회 */
	List<?> retrieveAcCustNoteList(CmmDefaultVO searchVO) throws Exception;

	/** 고객메모 목록 건수 */
	int retrieveAcCustNoteListCnt(CmmDefaultVO searchVO);

}
