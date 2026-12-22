package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaDisposalVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaDisposalDAO.java
 * @Description : 자산처분에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     한승우         최초생성
 * @ 2014.04.20     한승우         CSR-2014-0557 운영 오류 수정
 * @ 2017.06.16     황보람         CSR-2017-0062 페이징 오류 수정
 * @ 2019.02.09     서준호         CSR-2019-0653 컬럼 추가에 따른 수정
 * @ 2021.06.04     조은비         CSR-2021-0210 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faDisposalDAO")
public class FaDisposalDAO extends EgovAbstractMapper {

	/**
	 * 자산처분을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalVO
	 * @exception Exception
	 */
	public void insertFaDisposal(FaDisposalVO vo) throws Exception {
		insert("faDisposalDAO.insertFaDisposal", vo);
	}

	/**
	 * 자산처분을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalVO
	 * @exception Exception
	 */
	public void updateFaDisposal(FaDisposalVO vo) throws Exception {
		update("faDisposalDAO.updateFaDisposal", vo);
	}

	/**
	 * 자산처분을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalVO
	 * @exception Exception
	 */
	public void deleteFaDisposal(FaDisposalVO vo) throws Exception {
		delete("faDisposalDAO.deleteFaDisposal", vo);
	}

	/**
	 * 자산처분을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalVO
	 * @return 조회한 자산처분
	 * @exception Exception
	 */
	public FaDisposalVO selectFaDisposal(FaDisposalVO vo) throws Exception {
		return (FaDisposalVO) selectOne("faDisposalDAO.selectFaDisposal", vo);
	}

	/**
	 * 자산처분 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 목록
	 * @exception Exception
	 */
	public List<?> selectFaDisposalList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faDisposalDAO.selectFaDisposalList", searchVO);
	}

	/**
	 * 자산처분 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 총 갯수
	 * @exception
	 */
	public int selectFaDisposalListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faDisposalDAO.selectFaDisposalListTotCnt", searchVO);
	}

}
