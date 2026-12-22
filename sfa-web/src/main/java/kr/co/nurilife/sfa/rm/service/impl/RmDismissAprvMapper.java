package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmDismissAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmDismissAprvMapper.java
 * @Description : 해촉 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     장혜린         최초생성
 * @ 2016.02.06     임재현         CSR-2016-0767 화면 항목 변경
 * @ 2022.05.13     조은비         CSR-2022-0696 조회조건 추가
 * @ 2023.04.25     윤태식         CSR-2023-0652 불필요 로그 정리
 * @ 2024.11.11     오지은         CSR-2024-0134 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmDismissAprvMapper")
public interface RmDismissAprvMapper {

	/** 해촉 결재 등록 */
	void registRmDismissAprv(RmDismissAprvVO vo) throws Exception;

	/** 해촉 결재 수정 */
	void modifyRmDismissAprv(RmDismissAprvVO vo) throws Exception;

	/** 해촉 결재 삭제 */
	void removeRmDismissAprv(RmDismissAprvVO vo) throws Exception;

	/** 해촉 결재 상세조회 */
	RmDismissAprvVO retrieveRmDismissAprv(RmDismissAprvVO vo) throws Exception;

	/** 해촉 결재 목록조회 */
	List<?> retrieveRmDismissAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 해촉 결재 목록 건수 */
	int retrieveRmDismissAprvListCnt(CmmDefaultVO searchVO);

}
