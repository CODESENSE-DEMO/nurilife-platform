package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvAccessGrantHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvAccessGrantHistMapper.java
 * @Description : 데이터권한 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     권혁진         최초생성
 * @ 2019.01.23     권혁진         CSR-2019-0570 예외처리 보완
 * @ 2019.02.02     황보람         CSR-2019-0890 조회조건 추가
 * @ 2019.05.04     황보람         CSR-2019-0848 불필요 로그 정리
 * @ 2020.01.05     조은비         CSR-2020-0624 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvAccessGrantHistMapper")
public interface GvAccessGrantHistMapper {

	/** 데이터권한 변경이력 등록 */
	void registGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/** 데이터권한 변경이력 수정 */
	void modifyGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/** 데이터권한 변경이력 삭제 */
	void removeGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/** 데이터권한 변경이력 상세조회 */
	GvAccessGrantHistVO retrieveGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/** 데이터권한 변경이력 목록조회 */
	List<?> retrieveGvAccessGrantHistList(CmmDefaultVO searchVO) throws Exception;

	/** 데이터권한 변경이력 목록 건수 */
	int retrieveGvAccessGrantHistListCnt(CmmDefaultVO searchVO);

}
