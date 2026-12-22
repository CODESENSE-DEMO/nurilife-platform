package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StEtlJobTrgtService.java
 * @Description : 적재작업 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     윤태식         최초생성
 * @ 2020.01.08     조은비         CSR-2020-0882 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StEtlJobTrgtService {

	/**
	 * 적재작업 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/**
	 * 적재작업 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/**
	 * 적재작업 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/**
	 * 적재작업 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobTrgtVO
	 * @return 조회한 적재작업 처리대상
	 * @exception Exception
	 */
	StEtlJobTrgtVO retrieveStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception;

	/**
	 * 적재작업 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveStEtlJobTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 적재작업 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 처리대상 총 갯수
	 * @exception
	 */
	int retrieveStEtlJobTrgtListCnt(CmmDefaultVO searchVO);

}
