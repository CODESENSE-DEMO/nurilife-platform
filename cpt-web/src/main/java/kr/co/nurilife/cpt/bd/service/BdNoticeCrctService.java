package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdNoticeCrctService.java
 * @Description : 공지사항 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     윤태식         최초생성
 * @ 2019.02.07     최동욱         CSR-2019-0586 상품 개정 반영
 * @ 2020.04.23     권혁진         CSR-2020-0827 성능 개선(인덱스 힌트 추가)
 * @ 2022.04.26     김성훈         CSR-2022-0712 권한 체크 추가
 * @ 2023.11.12     임재현         CSR-2023-0365 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdNoticeCrctService {

	/**
	 * 공지사항 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/**
	 * 공지사항 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/**
	 * 공지사항 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/**
	 * 공지사항 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeCrctVO
	 * @return 조회한 공지사항 정정
	 * @exception Exception
	 */
	BdNoticeCrctVO retrieveBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/**
	 * 공지사항 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveBdNoticeCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 공지사항 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 정정 총 갯수
	 * @exception
	 */
	int retrieveBdNoticeCrctListCnt(CmmDefaultVO searchVO);

}
