package kr.co.nurilife.nbs.sy.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyBranchService.java
 * @Description : 지점 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     한승우         최초생성
 * @ 2013.01.14     신미경         CSR-2013-0544 신규 상품 대응
 * @ 2016.01.25     한승우         CSR-2016-0069 불필요 로그 정리
 * @ 2019.10.03     장혜린         CSR-2019-0083 성능 개선(인덱스 힌트 추가)
 * @ 2023.09.11     최동욱         CSR-2023-0189 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SyBranchService {

	/**
	 * 지점을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyBranchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSyBranch(SyBranchVO vo) throws Exception;

	/**
	 * 지점을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyBranchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSyBranch(SyBranchVO vo) throws Exception;

	/**
	 * 지점을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyBranchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSyBranch(SyBranchVO vo) throws Exception;

	/**
	 * 지점을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyBranchVO
	 * @return 조회한 지점
	 * @exception Exception
	 */
	SyBranchVO selectSyBranch(SyBranchVO vo) throws Exception;

	/**
	 * 지점 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지점 목록
	 * @exception Exception
	 */
	List<?> selectSyBranchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지점 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지점 총 갯수
	 * @exception
	 */
	int selectSyBranchListTotCnt(CmmDefaultVO searchVO);

}
