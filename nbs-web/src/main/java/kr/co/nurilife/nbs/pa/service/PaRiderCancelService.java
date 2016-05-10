package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaRiderCancelService.java
 * @Description : 특약해지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.11     한승우         최초생성
 * @ 2017.06.10     한승우         CSR-2017-0395 권한 체크 추가
 * @ 2017.06.17     권혁진         CSR-2017-0094 상품 개정 반영
 * @ 2021.11.04     박지영         CSR-2021-0124 금감원 지적사항 반영
 * @ 2022.12.24     장혜린         CSR-2022-0336 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaRiderCancelService {

	/**
	 * 특약해지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaRiderCancelVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/**
	 * 특약해지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaRiderCancelVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/**
	 * 특약해지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaRiderCancelVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/**
	 * 특약해지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRiderCancelVO
	 * @return 조회한 특약해지
	 * @exception Exception
	 */
	PaRiderCancelVO retrievePaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/**
	 * 특약해지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약해지 목록
	 * @exception Exception
	 */
	List<?> retrievePaRiderCancelList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 특약해지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약해지 총 갯수
	 * @exception
	 */
	int retrievePaRiderCancelListCnt(CmmDefaultVO searchVO);

}
