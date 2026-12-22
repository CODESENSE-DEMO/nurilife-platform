package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyCertIssueDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyCertIssueDaySumMapper.java
 * @Description : 증명서발급 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myCertIssueDaySumMapper")
public interface MyCertIssueDaySumMapper {

	/** 증명서발급 일집계 등록 */
	void registMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/** 증명서발급 일집계 수정 */
	void modifyMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/** 증명서발급 일집계 삭제 */
	void removeMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/** 증명서발급 일집계 상세조회 */
	MyCertIssueDaySumVO retrieveMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/** 증명서발급 일집계 목록조회 */
	List<?> retrieveMyCertIssueDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 증명서발급 일집계 목록 건수 */
	int retrieveMyCertIssueDaySumListCnt(CmmDefaultVO searchVO);

}
