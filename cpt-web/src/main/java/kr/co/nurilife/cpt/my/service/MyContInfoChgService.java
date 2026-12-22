package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyContInfoChgService.java
 * @Description : 계약정보변경 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     황보람         최초생성
 * @ 2022.03.11     김성훈         CSR-2022-0678 금감원 지적사항 반영
 * @ 2024.01.16     박지영         CSR-2024-0428 금감원 지적사항 반영
 * @ 2024.05.15     이정민         CSR-2024-0479 화면 항목 변경
 * @ 2024.06.03     권혁진         CSR-2024-0475 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyContInfoChgService {

	/**
	 * 계약정보변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/**
	 * 계약정보변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/**
	 * 계약정보변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/**
	 * 계약정보변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgVO
	 * @return 조회한 계약정보변경
	 * @exception Exception
	 */
	MyContInfoChgVO retrieveMyContInfoChg(MyContInfoChgVO vo) throws Exception;

	/**
	 * 계약정보변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 목록
	 * @exception Exception
	 */
	List<?> retrieveMyContInfoChgList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약정보변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 총 갯수
	 * @exception
	 */
	int retrieveMyContInfoChgListCnt(CmmDefaultVO searchVO);

}
