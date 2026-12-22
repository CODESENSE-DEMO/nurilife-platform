package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpKpiAprvService.java
 * @Description : 핵심지표 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     서준호         최초생성
 * @ 2021.06.16     신미경         CSR-2021-0327 차세대 전환 대응
 * @ 2021.11.13     윤태식         CSR-2021-0054 신규 상품 대응
 * @ 2021.12.10     박지영         CSR-2021-0531 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpKpiAprvService {

	/**
	 * 핵심지표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/**
	 * 핵심지표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/**
	 * 핵심지표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/**
	 * 핵심지표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiAprvVO
	 * @return 조회한 핵심지표 결재
	 * @exception Exception
	 */
	KpKpiAprvVO retrieveKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/**
	 * 핵심지표 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveKpKpiAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 핵심지표 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 결재 총 갯수
	 * @exception
	 */
	int retrieveKpKpiAprvListCnt(CmmDefaultVO searchVO);

}
