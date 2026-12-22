package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdBannerHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdBannerHistMapper.java
 * @Description : 배너 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     이정민         최초생성
 * @ 2023.10.15     황보람         CSR-2023-0619 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdBannerHistMapper")
public interface BdBannerHistMapper {

	/** 배너 변경이력 등록 */
	void registBdBannerHist(BdBannerHistVO vo) throws Exception;

	/** 배너 변경이력 수정 */
	void modifyBdBannerHist(BdBannerHistVO vo) throws Exception;

	/** 배너 변경이력 삭제 */
	void removeBdBannerHist(BdBannerHistVO vo) throws Exception;

	/** 배너 변경이력 상세조회 */
	BdBannerHistVO retrieveBdBannerHist(BdBannerHistVO vo) throws Exception;

	/** 배너 변경이력 목록조회 */
	List<?> retrieveBdBannerHistList(CmmDefaultVO searchVO) throws Exception;

	/** 배너 변경이력 목록 건수 */
	int retrieveBdBannerHistListCnt(CmmDefaultVO searchVO);

}
