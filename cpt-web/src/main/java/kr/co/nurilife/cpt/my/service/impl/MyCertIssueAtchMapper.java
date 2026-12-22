package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyCertIssueAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyCertIssueAtchMapper.java
 * @Description : 증명서발급 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     장혜린         최초생성
 * @ 2022.04.25     서준호         CSR-2022-0234 신규 상품 대응
 * @ 2022.07.09     김성훈         CSR-2022-0150 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myCertIssueAtchMapper")
public interface MyCertIssueAtchMapper {

	/** 증명서발급 첨부 등록 */
	void registMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception;

	/** 증명서발급 첨부 수정 */
	void modifyMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception;

	/** 증명서발급 첨부 삭제 */
	void removeMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception;

	/** 증명서발급 첨부 상세조회 */
	MyCertIssueAtchVO retrieveMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception;

	/** 증명서발급 첨부 목록조회 */
	List<?> retrieveMyCertIssueAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 증명서발급 첨부 목록 건수 */
	int retrieveMyCertIssueAtchListCnt(CmmDefaultVO searchVO);

}
