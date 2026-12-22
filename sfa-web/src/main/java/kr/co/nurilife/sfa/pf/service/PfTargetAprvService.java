package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfTargetAprvService.java
 * @Description : 영업목표 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     황보람         최초생성
 * @ 2016.01.02     서준호         CSR-2016-0388 예외처리 보완
 * @ 2017.08.19     강민호         CSR-2017-0259 성능 개선(인덱스 힌트 추가)
 * @ 2019.02.24     최동욱         CSR-2019-0506 금감원 지적사항 반영
 * @ 2020.05.01     최동욱         CSR-2020-0589 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfTargetAprvService {

	/**
	 * 영업목표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/**
	 * 영업목표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/**
	 * 영업목표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/**
	 * 영업목표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetAprvVO
	 * @return 조회한 영업목표 결재
	 * @exception Exception
	 */
	PfTargetAprvVO retrievePfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/**
	 * 영업목표 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 결재 목록
	 * @exception Exception
	 */
	List<?> retrievePfTargetAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업목표 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 결재 총 갯수
	 * @exception
	 */
	int retrievePfTargetAprvListCnt(CmmDefaultVO searchVO);

}
