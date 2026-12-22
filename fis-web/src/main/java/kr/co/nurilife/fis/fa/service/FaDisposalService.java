package kr.co.nurilife.fis.fa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaDisposalService.java
 * @Description : 자산처분 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     장혜린         최초생성
 * @ 2021.05.20     정수진         CSR-2021-0544 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FaDisposalService {

	/**
	 * 자산처분을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertFaDisposal(FaDisposalVO vo) throws Exception;

	/**
	 * 자산처분을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalVO
	 * @return void형
	 * @exception Exception
	 */
	void updateFaDisposal(FaDisposalVO vo) throws Exception;

	/**
	 * 자산처분을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteFaDisposal(FaDisposalVO vo) throws Exception;

	/**
	 * 자산처분을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalVO
	 * @return 조회한 자산처분
	 * @exception Exception
	 */
	FaDisposalVO selectFaDisposal(FaDisposalVO vo) throws Exception;

	/**
	 * 자산처분 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 목록
	 * @exception Exception
	 */
	List<?> selectFaDisposalList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자산처분 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 총 갯수
	 * @exception
	 */
	int selectFaDisposalListTotCnt(CmmDefaultVO searchVO);

}
