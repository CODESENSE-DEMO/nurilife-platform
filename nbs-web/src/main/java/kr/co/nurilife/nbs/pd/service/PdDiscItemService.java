package kr.co.nurilife.nbs.pd.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdDiscItemService.java
 * @Description : 고지항목 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.23     오지은         최초생성
 * @ 2020.02.09     한승우         CSR-2020-0238 페이징 오류 수정
 * @ 2023.10.11     한승우         CSR-2023-0382 예외처리 보완
 * @ 2023.10.16     오지은         CSR-2023-0093 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PdDiscItemService {

	/**
	 * 고지항목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdDiscItemVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertPdDiscItem(PdDiscItemVO vo) throws Exception;

	/**
	 * 고지항목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdDiscItemVO
	 * @return void형
	 * @exception Exception
	 */
	void updatePdDiscItem(PdDiscItemVO vo) throws Exception;

	/**
	 * 고지항목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdDiscItemVO
	 * @return void형
	 * @exception Exception
	 */
	void deletePdDiscItem(PdDiscItemVO vo) throws Exception;

	/**
	 * 고지항목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdDiscItemVO
	 * @return 조회한 고지항목
	 * @exception Exception
	 */
	PdDiscItemVO selectPdDiscItem(PdDiscItemVO vo) throws Exception;

	/**
	 * 고지항목 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지항목 목록
	 * @exception Exception
	 */
	List<?> selectPdDiscItemList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고지항목 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지항목 총 갯수
	 * @exception
	 */
	int selectPdDiscItemListTotCnt(CmmDefaultVO searchVO);

}
