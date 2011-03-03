package kr.co.nurilife.nbs.pd.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdRateService.java
 * @Description : 보험료율 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.09     권혁진         최초생성
 * @ 2018.02.17     윤태식         CSR-2018-0206 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PdRateService {

	/**
	 * 보험료율을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdRateVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertPdRate(PdRateVO vo) throws Exception;

	/**
	 * 보험료율을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdRateVO
	 * @return void형
	 * @exception Exception
	 */
	void updatePdRate(PdRateVO vo) throws Exception;

	/**
	 * 보험료율을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdRateVO
	 * @return void형
	 * @exception Exception
	 */
	void deletePdRate(PdRateVO vo) throws Exception;

	/**
	 * 보험료율을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRateVO
	 * @return 조회한 보험료율
	 * @exception Exception
	 */
	PdRateVO selectPdRate(PdRateVO vo) throws Exception;

	/**
	 * 보험료율 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료율 목록
	 * @exception Exception
	 */
	List<?> selectPdRateList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험료율 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료율 총 갯수
	 * @exception
	 */
	int selectPdRateListTotCnt(CmmDefaultVO searchVO);

}
