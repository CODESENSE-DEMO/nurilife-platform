package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvAccessGrantAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvAccessGrantAprvMapper.java
 * @Description : 데이터권한 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     김성훈         최초생성
 * @ 2018.07.20     서준호         CSR-2018-0703 개인정보 마스킹 적용
 * @ 2022.02.13     권혁진         CSR-2022-0743 운영 오류 수정
 * @ 2023.03.08     박지영         CSR-2023-0590 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvAccessGrantAprvMapper")
public interface GvAccessGrantAprvMapper {

	/** 데이터권한 결재 등록 */
	void registGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/** 데이터권한 결재 수정 */
	void modifyGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/** 데이터권한 결재 삭제 */
	void removeGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/** 데이터권한 결재 상세조회 */
	GvAccessGrantAprvVO retrieveGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/** 데이터권한 결재 목록조회 */
	List<?> retrieveGvAccessGrantAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 데이터권한 결재 목록 건수 */
	int retrieveGvAccessGrantAprvListCnt(CmmDefaultVO searchVO);

}
