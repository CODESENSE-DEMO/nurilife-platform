package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmContTransferDtlService.java
 * @Description : 계약이관 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     한승우         최초생성
 * @ 2020.03.23     권혁진         CSR-2020-0097 성능 개선(인덱스 힌트 추가)
 * @ 2023.07.26     김성훈         CSR-2023-0303 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmContTransferDtlService {

	/**
	 * 계약이관 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/**
	 * 계약이관 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/**
	 * 계약이관 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/**
	 * 계약이관 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferDtlVO
	 * @return 조회한 계약이관 상세
	 * @exception Exception
	 */
	RmContTransferDtlVO retrieveRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/**
	 * 계약이관 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 상세 목록
	 * @exception Exception
	 */
	List<?> retrieveRmContTransferDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약이관 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 상세 총 갯수
	 * @exception
	 */
	int retrieveRmContTransferDtlListCnt(CmmDefaultVO searchVO);

}
