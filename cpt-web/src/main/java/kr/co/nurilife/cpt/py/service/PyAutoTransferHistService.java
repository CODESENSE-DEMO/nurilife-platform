package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyAutoTransferHistService.java
 * @Description : 자동이체신청 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     장혜린         최초생성
 * @ 2020.09.18     장혜린         CSR-2020-0622 운영 오류 수정
 * @ 2023.02.03     한승우         CSR-2023-0464 신규 상품 대응
 * @ 2023.11.26     조은비         CSR-2023-0412 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyAutoTransferHistService {

	/**
	 * 자동이체신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/**
	 * 자동이체신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/**
	 * 자동이체신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/**
	 * 자동이체신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferHistVO
	 * @return 조회한 자동이체신청 변경이력
	 * @exception Exception
	 */
	PyAutoTransferHistVO retrievePyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception;

	/**
	 * 자동이체신청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrievePyAutoTransferHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자동이체신청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 변경이력 총 갯수
	 * @exception
	 */
	int retrievePyAutoTransferHistListCnt(CmmDefaultVO searchVO);

}
