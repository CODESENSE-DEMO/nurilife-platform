package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StEtlJobTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StEtlJobTrgtMapper.java
 * @Description : 적재작업 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     이정민         최초생성
 * @ 2018.01.10     조은비         CSR-2018-0594 성능 개선(인덱스 힌트 추가)
 * @ 2018.09.26     장혜린         CSR-2018-0757 성능 개선(인덱스 힌트 추가)
 * @ 2022.09.11     서준호         CSR-2022-0821 불필요 로그 정리
 * @ 2023.04.28     황보람         CSR-2023-0621 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stEtlJobTrgtMapper")
public interface StEtlJobTrgtMapper {

	/** 적재작업 처리대상 등록 */
	void registStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/** 적재작업 처리대상 수정 */
	void modifyStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/** 적재작업 처리대상 삭제 */
	void removeStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/** 적재작업 처리대상 상세조회 */
	StEtlJobTrgtVO retrieveStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/** 적재작업 처리대상 목록조회 */
	List<?> retrieveStEtlJobTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 적재작업 처리대상 목록 건수 */
	int retrieveStEtlJobTrgtListCnt(CmmDefaultVO searchVO);

}
