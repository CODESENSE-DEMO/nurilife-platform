package kr.co.nurilife.nbs.uw.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwMedicalService.java
 * @Description : 건강검진 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.06     한승우         최초생성
 * @ 2013.04.13     신미경         CSR-2013-0635 예외처리 보완
 * @ 2016.06.24     임재현         CSR-2016-0197 컬럼 추가에 따른 수정
 * @ 2019.06.08     신미경         CSR-2019-0727 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface UwMedicalService {

	/**
	 * 건강검진을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwMedicalVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertUwMedical(UwMedicalVO vo) throws Exception;

	/**
	 * 건강검진을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwMedicalVO
	 * @return void형
	 * @exception Exception
	 */
	void updateUwMedical(UwMedicalVO vo) throws Exception;

	/**
	 * 건강검진을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwMedicalVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteUwMedical(UwMedicalVO vo) throws Exception;

	/**
	 * 건강검진을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwMedicalVO
	 * @return 조회한 건강검진
	 * @exception Exception
	 */
	UwMedicalVO selectUwMedical(UwMedicalVO vo) throws Exception;

	/**
	 * 건강검진 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 건강검진 목록
	 * @exception Exception
	 */
	List<?> selectUwMedicalList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 건강검진 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 건강검진 총 갯수
	 * @exception
	 */
	int selectUwMedicalListTotCnt(CmmDefaultVO searchVO);

}
