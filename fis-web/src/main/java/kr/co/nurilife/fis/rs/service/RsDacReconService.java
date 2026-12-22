package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsDacReconService.java
 * @Description : 이연신계약비 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     한승우         최초생성
 * @ 2015.01.18     한승우         CSR-2015-0486 불필요 로그 정리
 * @ 2016.06.12     오지은         CSR-2016-0427 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsDacReconService {

	/**
	 * 이연신계약비 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsDacRecon(RsDacReconVO vo) throws Exception;

	/**
	 * 이연신계약비 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsDacRecon(RsDacReconVO vo) throws Exception;

	/**
	 * 이연신계약비 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsDacRecon(RsDacReconVO vo) throws Exception;

	/**
	 * 이연신계약비 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacReconVO
	 * @return 조회한 이연신계약비 대사
	 * @exception Exception
	 */
	RsDacReconVO selectRsDacRecon(RsDacReconVO vo) throws Exception;

	/**
	 * 이연신계약비 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 대사 목록
	 * @exception Exception
	 */
	List<?> selectRsDacReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이연신계약비 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 대사 총 갯수
	 * @exception
	 */
	int selectRsDacReconListTotCnt(CmmDefaultVO searchVO);

}
