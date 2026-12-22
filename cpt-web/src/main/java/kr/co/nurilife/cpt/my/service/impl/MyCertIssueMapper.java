package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyCertIssueVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyCertIssueMapper.java
 * @Description : 증명서발급 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     임재현         최초생성
 * @ 2019.01.06     최동욱         CSR-2019-0332 상품 개정 반영
 * @ 2021.08.11     권혁진         CSR-2021-0080 검색조건 기본값 변경
 * @ 2022.02.12     한승우         CSR-2022-0406 조회조건 추가
 * @ 2023.10.20     최동욱         CSR-2023-0861 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myCertIssueMapper")
public interface MyCertIssueMapper {

	/** 증명서발급 등록 */
	void registMyCertIssue(MyCertIssueVO vo) throws Exception;

	/** 증명서발급 수정 */
	void modifyMyCertIssue(MyCertIssueVO vo) throws Exception;

	/** 증명서발급 삭제 */
	void removeMyCertIssue(MyCertIssueVO vo) throws Exception;

	/** 증명서발급 상세조회 */
	MyCertIssueVO retrieveMyCertIssue(MyCertIssueVO vo) throws Exception;

	/** 증명서발급 목록조회 */
	List<?> retrieveMyCertIssueList(CmmDefaultVO searchVO) throws Exception;

	/** 증명서발급 목록 건수 */
	int retrieveMyCertIssueListCnt(CmmDefaultVO searchVO);

}
