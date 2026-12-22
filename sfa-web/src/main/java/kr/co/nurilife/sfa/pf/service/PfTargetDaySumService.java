package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfTargetDaySumService.java
 * @Description : 영업목표 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     강민호         최초생성
 * @ 2016.04.02     임재현         CSR-2016-0889 화면 항목 변경
 * @ 2020.03.18     이정민         CSR-2020-0132 운영 오류 수정
 * @ 2021.06.10     권혁진         CSR-2021-0607 조회조건 추가
 * @ 2023.05.18     한승우         CSR-2023-0568 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfTargetDaySumService {

	/**
	 * 영업목표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/**
	 * 영업목표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/**
	 * 영업목표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/**
	 * 영업목표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetDaySumVO
	 * @return 조회한 영업목표 일집계
	 * @exception Exception
	 */
	PfTargetDaySumVO retrievePfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/**
	 * 영업목표 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 일집계 목록
	 * @exception Exception
	 */
	List<?> retrievePfTargetDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업목표 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 일집계 총 갯수
	 * @exception
	 */
	int retrievePfTargetDaySumListCnt(CmmDefaultVO searchVO);

}
