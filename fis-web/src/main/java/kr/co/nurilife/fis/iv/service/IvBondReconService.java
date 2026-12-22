package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvBondReconService.java
 * @Description : 채권투자 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     최동욱         최초생성
 * @ 2013.04.12     강민호         CSR-2013-0664 예외처리 보완
 * @ 2020.03.04     윤태식         CSR-2020-0173 권한 체크 추가
 * @ 2020.07.28     신미경         CSR-2020-0825 화면 항목 변경
 * @ 2021.11.01     서준호         CSR-2021-0077 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvBondReconService {

	/**
	 * 채권투자 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvBondRecon(IvBondReconVO vo) throws Exception;

	/**
	 * 채권투자 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvBondRecon(IvBondReconVO vo) throws Exception;

	/**
	 * 채권투자 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvBondRecon(IvBondReconVO vo) throws Exception;

	/**
	 * 채권투자 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondReconVO
	 * @return 조회한 채권투자 대사
	 * @exception Exception
	 */
	IvBondReconVO selectIvBondRecon(IvBondReconVO vo) throws Exception;

	/**
	 * 채권투자 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 대사 목록
	 * @exception Exception
	 */
	List<?> selectIvBondReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 채권투자 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 대사 총 갯수
	 * @exception
	 */
	int selectIvBondReconListTotCnt(CmmDefaultVO searchVO);

}
