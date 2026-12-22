package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaDisposalAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaDisposalAprvDAO.java
 * @Description : 자산처분 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     한승우         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faDisposalAprvDAO")
public class FaDisposalAprvDAO extends EgovAbstractMapper {

	/**
	 * 자산처분 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalAprvVO
	 * @exception Exception
	 */
	public void insertFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		insert("faDisposalAprvDAO.insertFaDisposalAprv", vo);
	}

	/**
	 * 자산처분 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalAprvVO
	 * @exception Exception
	 */
	public void updateFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		update("faDisposalAprvDAO.updateFaDisposalAprv", vo);
	}

	/**
	 * 자산처분 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalAprvVO
	 * @exception Exception
	 */
	public void deleteFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		delete("faDisposalAprvDAO.deleteFaDisposalAprv", vo);
	}

	/**
	 * 자산처분 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAprvVO
	 * @return 조회한 자산처분 결재
	 * @exception Exception
	 */
	public FaDisposalAprvVO selectFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		return (FaDisposalAprvVO) selectOne("faDisposalAprvDAO.selectFaDisposalAprv", vo);
	}

	/**
	 * 자산처분 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 결재 목록
	 * @exception Exception
	 */
	public List<?> selectFaDisposalAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faDisposalAprvDAO.selectFaDisposalAprvList", searchVO);
	}

	/**
	 * 자산처분 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 결재 총 갯수
	 * @exception
	 */
	public int selectFaDisposalAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faDisposalAprvDAO.selectFaDisposalAprvListTotCnt", searchVO);
	}

}
