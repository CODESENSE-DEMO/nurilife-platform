package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdBannerDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdBannerDaySumMapper.java
 * @Description : 배너 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     황보람         최초생성
 * @ 2019.11.17     오지은         CSR-2019-0756 예외처리 보완
 * @ 2021.07.06     한승우         CSR-2021-0340 페이징 오류 수정
 * @ 2022.05.08     황보람         CSR-2022-0094 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdBannerDaySumMapper")
public interface BdBannerDaySumMapper {

	/** 배너 일집계 등록 */
	void registBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/** 배너 일집계 수정 */
	void modifyBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/** 배너 일집계 삭제 */
	void removeBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/** 배너 일집계 상세조회 */
	BdBannerDaySumVO retrieveBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/** 배너 일집계 목록조회 */
	List<?> retrieveBdBannerDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 배너 일집계 목록 건수 */
	int retrieveBdBannerDaySumListCnt(CmmDefaultVO searchVO);

}
