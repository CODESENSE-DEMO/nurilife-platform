package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaDisposalHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaDisposalHistDAO.java
 * @Description : 자산처분 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     윤태식         최초생성
 * @ 2017.12.10     정수진         CSR-2017-0842 권한 체크 추가
 * @ 2019.05.22     한승우         CSR-2019-0784 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faDisposalHistDAO")
public class FaDisposalHistDAO extends EgovAbstractMapper {

	/**
	 * 자산처분 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalHistVO
	 * @exception Exception
	 */
	public void insertFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		insert("faDisposalHistDAO.insertFaDisposalHist", vo);
	}

	/**
	 * 자산처분 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalHistVO
	 * @exception Exception
	 */
	public void updateFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		update("faDisposalHistDAO.updateFaDisposalHist", vo);
	}

	/**
	 * 자산처분 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalHistVO
	 * @exception Exception
	 */
	public void deleteFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		delete("faDisposalHistDAO.deleteFaDisposalHist", vo);
	}

	/**
	 * 자산처분 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalHistVO
	 * @return 조회한 자산처분 변경이력
	 * @exception Exception
	 */
	public FaDisposalHistVO selectFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		return (FaDisposalHistVO) selectOne("faDisposalHistDAO.selectFaDisposalHist", vo);
	}

	/**
	 * 자산처분 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectFaDisposalHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faDisposalHistDAO.selectFaDisposalHistList", searchVO);
	}

	/**
	 * 자산처분 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 변경이력 총 갯수
	 * @exception
	 */
	public int selectFaDisposalHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faDisposalHistDAO.selectFaDisposalHistListTotCnt", searchVO);
	}

}
