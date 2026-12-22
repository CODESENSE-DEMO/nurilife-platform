package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityResultAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityResultAtchMapper.java
 * @Description : 품질점검결과 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     박지영         최초생성
 * @ 2020.06.03     김성훈         CSR-2020-0669 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.07     오지은         CSR-2023-0514 금감원 지적사항 반영
 * @ 2024.01.19     임재현         CSR-2024-0192 컬럼 추가에 따른 수정
 * @ 2024.04.20     조은비         CSR-2024-0200 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityResultAtchMapper")
public interface DqQualityResultAtchMapper {

	/** 품질점검결과 첨부 등록 */
	void registDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/** 품질점검결과 첨부 수정 */
	void modifyDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/** 품질점검결과 첨부 삭제 */
	void removeDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/** 품질점검결과 첨부 상세조회 */
	DqQualityResultAtchVO retrieveDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/** 품질점검결과 첨부 목록조회 */
	List<?> retrieveDqQualityResultAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 품질점검결과 첨부 목록 건수 */
	int retrieveDqQualityResultAtchListCnt(CmmDefaultVO searchVO);

}
