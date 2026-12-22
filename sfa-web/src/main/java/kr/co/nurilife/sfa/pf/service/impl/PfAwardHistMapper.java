package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfAwardHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfAwardHistMapper.java
 * @Description : 시상 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     조은비         최초생성
 * @ 2019.11.18     서준호         CSR-2019-0588 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfAwardHistMapper")
public interface PfAwardHistMapper {

	/** 시상 변경이력 등록 */
	void registPfAwardHist(PfAwardHistVO vo) throws Exception;

	/** 시상 변경이력 수정 */
	void modifyPfAwardHist(PfAwardHistVO vo) throws Exception;

	/** 시상 변경이력 삭제 */
	void removePfAwardHist(PfAwardHistVO vo) throws Exception;

	/** 시상 변경이력 상세조회 */
	PfAwardHistVO retrievePfAwardHist(PfAwardHistVO vo) throws Exception;

	/** 시상 변경이력 목록조회 */
	List<?> retrievePfAwardHistList(CmmDefaultVO searchVO) throws Exception;

	/** 시상 변경이력 목록 건수 */
	int retrievePfAwardHistListCnt(CmmDefaultVO searchVO);

}
