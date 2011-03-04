package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbContractService.java
 * @Description : 청약 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     황보람         최초생성
 * @ 2014.08.17     최동욱         CSR-2014-0781 신규 상품 대응
 * @ 2019.06.14     윤태식         CSR-2019-0596 성능 개선(인덱스 힌트 추가)
 * @ 2022.08.01     신미경         CSR-2022-0787 신규 상품 대응
 * @ 2023.09.01     한승우         CSR-2023-0609 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbContractService {

	/**
	 * 청약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbContractVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbContract(NbContractVO vo) throws Exception;

	/**
	 * 청약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbContractVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbContract(NbContractVO vo) throws Exception;

	/**
	 * 청약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbContractVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbContract(NbContractVO vo) throws Exception;

	/**
	 * 청약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbContractVO
	 * @return 조회한 청약
	 * @exception Exception
	 */
	NbContractVO selectNbContract(NbContractVO vo) throws Exception;

	/**
	 * 청약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약 목록
	 * @exception Exception
	 */
	List<?> selectNbContractList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 청약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약 총 갯수
	 * @exception
	 */
	int selectNbContractListTotCnt(CmmDefaultVO searchVO);

}
