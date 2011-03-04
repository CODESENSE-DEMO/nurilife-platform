package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbStatusHistService.java
 * @Description : 청약상태이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     장혜린         최초생성
 * @ 2014.05.02     한승우         CSR-2014-0628 검색조건 기본값 변경
 * @ 2016.06.05     강민호         CSR-2016-0375 권한 체크 추가
 * @ 2017.01.02     서준호         CSR-2017-0096 화면 항목 변경
 * @ 2023.09.02     신미경         CSR-2023-0422 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbStatusHistService {

	/**
	 * 청약상태이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbStatusHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbStatusHist(NbStatusHistVO vo) throws Exception;

	/**
	 * 청약상태이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbStatusHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbStatusHist(NbStatusHistVO vo) throws Exception;

	/**
	 * 청약상태이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbStatusHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbStatusHist(NbStatusHistVO vo) throws Exception;

	/**
	 * 청약상태이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbStatusHistVO
	 * @return 조회한 청약상태이력
	 * @exception Exception
	 */
	NbStatusHistVO selectNbStatusHist(NbStatusHistVO vo) throws Exception;

	/**
	 * 청약상태이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약상태이력 목록
	 * @exception Exception
	 */
	List<?> selectNbStatusHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 청약상태이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약상태이력 총 갯수
	 * @exception
	 */
	int selectNbStatusHistListTotCnt(CmmDefaultVO searchVO);

}
