package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdNoticeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdNoticeHistMapper.java
 * @Description : 공지사항 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     임재현         최초생성
 * @ 2020.02.07     신미경         CSR-2020-0221 개인정보 마스킹 적용
 * @ 2022.09.20     한승우         CSR-2022-0225 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdNoticeHistMapper")
public interface BdNoticeHistMapper {

	/** 공지사항 변경이력 등록 */
	void registBdNoticeHist(BdNoticeHistVO vo) throws Exception;

	/** 공지사항 변경이력 수정 */
	void modifyBdNoticeHist(BdNoticeHistVO vo) throws Exception;

	/** 공지사항 변경이력 삭제 */
	void removeBdNoticeHist(BdNoticeHistVO vo) throws Exception;

	/** 공지사항 변경이력 상세조회 */
	BdNoticeHistVO retrieveBdNoticeHist(BdNoticeHistVO vo) throws Exception;

	/** 공지사항 변경이력 목록조회 */
	List<?> retrieveBdNoticeHistList(CmmDefaultVO searchVO) throws Exception;

	/** 공지사항 변경이력 목록 건수 */
	int retrieveBdNoticeHistListCnt(CmmDefaultVO searchVO);

}
