package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmContTransferHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmContTransferHistMapper.java
 * @Description : 계약이관 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     윤태식         최초생성
 * @ 2022.03.18     오지은         CSR-2022-0774 운영 오류 수정
 * @ 2022.04.26     김성훈         CSR-2022-0867 개인정보 마스킹 적용
 * @ 2022.12.22     조은비         CSR-2022-0123 화면 항목 변경
 * @ 2023.08.19     장혜린         CSR-2023-0884 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmContTransferHistMapper")
public interface RmContTransferHistMapper {

	/** 계약이관 변경이력 등록 */
	void registRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/** 계약이관 변경이력 수정 */
	void modifyRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/** 계약이관 변경이력 삭제 */
	void removeRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/** 계약이관 변경이력 상세조회 */
	RmContTransferHistVO retrieveRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/** 계약이관 변경이력 목록조회 */
	List<?> retrieveRmContTransferHistList(CmmDefaultVO searchVO) throws Exception;

	/** 계약이관 변경이력 목록 건수 */
	int retrieveRmContTransferHistListCnt(CmmDefaultVO searchVO);

}
