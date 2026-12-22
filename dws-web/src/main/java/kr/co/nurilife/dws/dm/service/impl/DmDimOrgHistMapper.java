package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimOrgHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimOrgHistMapper.java
 * @Description : 조직차원 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     박지영         최초생성
 * @ 2019.10.07     장혜린         CSR-2019-0405 권한 체크 추가
 * @ 2020.12.08     임재현         CSR-2020-0339 검색조건 기본값 변경
 * @ 2024.06.02     윤태식         CSR-2024-0522 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimOrgHistMapper")
public interface DmDimOrgHistMapper {

	/** 조직차원 변경이력 등록 */
	void registDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/** 조직차원 변경이력 수정 */
	void modifyDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/** 조직차원 변경이력 삭제 */
	void removeDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/** 조직차원 변경이력 상세조회 */
	DmDimOrgHistVO retrieveDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/** 조직차원 변경이력 목록조회 */
	List<?> retrieveDmDimOrgHistList(CmmDefaultVO searchVO) throws Exception;

	/** 조직차원 변경이력 목록 건수 */
	int retrieveDmDimOrgHistListCnt(CmmDefaultVO searchVO);

}
