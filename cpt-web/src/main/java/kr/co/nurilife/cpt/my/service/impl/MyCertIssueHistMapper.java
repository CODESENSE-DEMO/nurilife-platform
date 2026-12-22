package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyCertIssueHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyCertIssueHistMapper.java
 * @Description : 증명서발급 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     장혜린         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myCertIssueHistMapper")
public interface MyCertIssueHistMapper {

	/** 증명서발급 변경이력 등록 */
	void registMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/** 증명서발급 변경이력 수정 */
	void modifyMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/** 증명서발급 변경이력 삭제 */
	void removeMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/** 증명서발급 변경이력 상세조회 */
	MyCertIssueHistVO retrieveMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/** 증명서발급 변경이력 목록조회 */
	List<?> retrieveMyCertIssueHistList(CmmDefaultVO searchVO) throws Exception;

	/** 증명서발급 변경이력 목록 건수 */
	int retrieveMyCertIssueHistListCnt(CmmDefaultVO searchVO);

}
