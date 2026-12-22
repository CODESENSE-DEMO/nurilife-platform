package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcRemedyHistService.java
 * @Description : 개선과제 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     오지은         최초생성
 * @ 2018.04.15     정수진         CSR-2018-0454 화면 항목 변경
 * @ 2019.08.09     권혁진         CSR-2019-0633 신규 상품 대응
 * @ 2020.02.06     윤태식         CSR-2020-0105 불필요 로그 정리
 * @ 2024.08.26     임재현         CSR-2024-0043 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcRemedyHistService {

	/**
	 * 개선과제 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcRemedyHist(VcRemedyHistVO vo) throws Exception;

	/**
	 * 개선과제 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcRemedyHist(VcRemedyHistVO vo) throws Exception;

	/**
	 * 개선과제 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcRemedyHist(VcRemedyHistVO vo) throws Exception;

	/**
	 * 개선과제 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyHistVO
	 * @return 조회한 개선과제 변경이력
	 * @exception Exception
	 */
	VcRemedyHistVO selectVcRemedyHist(VcRemedyHistVO vo) throws Exception;

	/**
	 * 개선과제 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectVcRemedyHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 개선과제 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 변경이력 총 갯수
	 * @exception
	 */
	int selectVcRemedyHistListTotCnt(CmmDefaultVO searchVO);

}
