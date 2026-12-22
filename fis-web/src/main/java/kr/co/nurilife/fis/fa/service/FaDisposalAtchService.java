package kr.co.nurilife.fis.fa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaDisposalAtchService.java
 * @Description : 자산처분 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     신미경         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FaDisposalAtchService {

	/**
	 * 자산처분 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertFaDisposalAtch(FaDisposalAtchVO vo) throws Exception;

	/**
	 * 자산처분 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateFaDisposalAtch(FaDisposalAtchVO vo) throws Exception;

	/**
	 * 자산처분 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteFaDisposalAtch(FaDisposalAtchVO vo) throws Exception;

	/**
	 * 자산처분 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAtchVO
	 * @return 조회한 자산처분 첨부
	 * @exception Exception
	 */
	FaDisposalAtchVO selectFaDisposalAtch(FaDisposalAtchVO vo) throws Exception;

	/**
	 * 자산처분 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 첨부 목록
	 * @exception Exception
	 */
	List<?> selectFaDisposalAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자산처분 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 첨부 총 갯수
	 * @exception
	 */
	int selectFaDisposalAtchListTotCnt(CmmDefaultVO searchVO);

}
