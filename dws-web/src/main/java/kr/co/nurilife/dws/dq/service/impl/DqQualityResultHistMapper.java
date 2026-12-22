package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityResultHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityResultHistMapper.java
 * @Description : 품질점검결과 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     서준호         최초생성
 * @ 2018.10.07     박지영         CSR-2018-0875 정렬순서 변경
 * @ 2019.05.05     서준호         CSR-2019-0318 상품 개정 반영
 * @ 2020.09.20     윤태식         CSR-2020-0027 운영 오류 수정
 * @ 2024.12.10     강민호         CSR-2024-0170 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityResultHistMapper")
public interface DqQualityResultHistMapper {

	/** 품질점검결과 변경이력 등록 */
	void registDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/** 품질점검결과 변경이력 수정 */
	void modifyDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/** 품질점검결과 변경이력 삭제 */
	void removeDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/** 품질점검결과 변경이력 상세조회 */
	DqQualityResultHistVO retrieveDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/** 품질점검결과 변경이력 목록조회 */
	List<?> retrieveDqQualityResultHistList(CmmDefaultVO searchVO) throws Exception;

	/** 품질점검결과 변경이력 목록 건수 */
	int retrieveDqQualityResultHistListCnt(CmmDefaultVO searchVO);

}
