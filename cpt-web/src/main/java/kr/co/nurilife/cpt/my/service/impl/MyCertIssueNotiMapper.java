package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyCertIssueNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyCertIssueNotiMapper.java
 * @Description : 증명서발급 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myCertIssueNotiMapper")
public interface MyCertIssueNotiMapper {

	/** 증명서발급 통지 등록 */
	void registMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/** 증명서발급 통지 수정 */
	void modifyMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/** 증명서발급 통지 삭제 */
	void removeMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/** 증명서발급 통지 상세조회 */
	MyCertIssueNotiVO retrieveMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/** 증명서발급 통지 목록조회 */
	List<?> retrieveMyCertIssueNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 증명서발급 통지 목록 건수 */
	int retrieveMyCertIssueNotiListCnt(CmmDefaultVO searchVO);

}
