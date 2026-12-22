package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqInquiryAtchService.java
 * @Description : 온라인문의 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     한승우         최초생성
 * @ 2019.12.07     강민호         CSR-2019-0286 예외처리 보완
 * @ 2021.04.12     강민호         CSR-2021-0265 운영 오류 수정
 * @ 2021.06.03     이정민         CSR-2021-0291 개인정보 마스킹 적용
 * @ 2024.01.06     임재현         CSR-2024-0822 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqInquiryAtchService {

	/**
	 * 온라인문의 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqInquiryAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/**
	 * 온라인문의 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqInquiryAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/**
	 * 온라인문의 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqInquiryAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/**
	 * 온라인문의 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryAtchVO
	 * @return 조회한 온라인문의 첨부
	 * @exception Exception
	 */
	RqInquiryAtchVO retrieveRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/**
	 * 온라인문의 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveRqInquiryAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 온라인문의 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 첨부 총 갯수
	 * @exception
	 */
	int retrieveRqInquiryAtchListCnt(CmmDefaultVO searchVO);

}
