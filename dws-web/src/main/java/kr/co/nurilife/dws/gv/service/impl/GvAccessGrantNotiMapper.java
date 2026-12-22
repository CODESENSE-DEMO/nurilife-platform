package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvAccessGrantNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvAccessGrantNotiMapper.java
 * @Description : 데이터권한 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     조은비         최초생성
 * @ 2018.01.15     박지영         CSR-2018-0342 정렬순서 변경
 * @ 2018.12.17     박지영         CSR-2018-0687 예외처리 보완
 * @ 2024.01.05     서준호         CSR-2024-0860 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvAccessGrantNotiMapper")
public interface GvAccessGrantNotiMapper {

	/** 데이터권한 통지 등록 */
	void registGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/** 데이터권한 통지 수정 */
	void modifyGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/** 데이터권한 통지 삭제 */
	void removeGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/** 데이터권한 통지 상세조회 */
	GvAccessGrantNotiVO retrieveGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/** 데이터권한 통지 목록조회 */
	List<?> retrieveGvAccessGrantNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 데이터권한 통지 목록 건수 */
	int retrieveGvAccessGrantNotiListCnt(CmmDefaultVO searchVO);

}
