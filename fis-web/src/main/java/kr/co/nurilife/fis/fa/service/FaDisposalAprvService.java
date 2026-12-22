package kr.co.nurilife.fis.fa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaDisposalAprvService.java
 * @Description : 자산처분 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     최동욱         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FaDisposalAprvService {

	/**
	 * 자산처분 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertFaDisposalAprv(FaDisposalAprvVO vo) throws Exception;

	/**
	 * 자산처분 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateFaDisposalAprv(FaDisposalAprvVO vo) throws Exception;

	/**
	 * 자산처분 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteFaDisposalAprv(FaDisposalAprvVO vo) throws Exception;

	/**
	 * 자산처분 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAprvVO
	 * @return 조회한 자산처분 결재
	 * @exception Exception
	 */
	FaDisposalAprvVO selectFaDisposalAprv(FaDisposalAprvVO vo) throws Exception;

	/**
	 * 자산처분 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 결재 목록
	 * @exception Exception
	 */
	List<?> selectFaDisposalAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자산처분 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 결재 총 갯수
	 * @exception
	 */
	int selectFaDisposalAprvListTotCnt(CmmDefaultVO searchVO);

}
