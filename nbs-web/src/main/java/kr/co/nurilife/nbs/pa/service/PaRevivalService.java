package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaRevivalService.java
 * @Description : 부활 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.25     박지영         최초생성
 * @ 2018.04.27     정수진         CSR-2018-0838 신규 상품 대응
 * @ 2024.05.02     황보람         CSR-2024-0353 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaRevivalService {

	/**
	 * 부활을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaRevivalVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaRevival(PaRevivalVO vo) throws Exception;

	/**
	 * 부활을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaRevivalVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaRevival(PaRevivalVO vo) throws Exception;

	/**
	 * 부활을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaRevivalVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaRevival(PaRevivalVO vo) throws Exception;

	/**
	 * 부활을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRevivalVO
	 * @return 조회한 부활
	 * @exception Exception
	 */
	PaRevivalVO retrievePaRevival(PaRevivalVO vo) throws Exception;

	/**
	 * 부활 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부활 목록
	 * @exception Exception
	 */
	List<?> retrievePaRevivalList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 부활 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부활 총 갯수
	 * @exception
	 */
	int retrievePaRevivalListCnt(CmmDefaultVO searchVO);

}
