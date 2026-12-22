package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaDisposalAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaDisposalAtchDAO.java
 * @Description : 자산처분 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     최동욱         최초생성
 * @ 2021.04.19     임재현         CSR-2021-0722 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faDisposalAtchDAO")
public class FaDisposalAtchDAO extends EgovAbstractMapper {

	/**
	 * 자산처분 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalAtchVO
	 * @exception Exception
	 */
	public void insertFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		insert("faDisposalAtchDAO.insertFaDisposalAtch", vo);
	}

	/**
	 * 자산처분 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalAtchVO
	 * @exception Exception
	 */
	public void updateFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		update("faDisposalAtchDAO.updateFaDisposalAtch", vo);
	}

	/**
	 * 자산처분 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalAtchVO
	 * @exception Exception
	 */
	public void deleteFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		delete("faDisposalAtchDAO.deleteFaDisposalAtch", vo);
	}

	/**
	 * 자산처분 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAtchVO
	 * @return 조회한 자산처분 첨부
	 * @exception Exception
	 */
	public FaDisposalAtchVO selectFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		return (FaDisposalAtchVO) selectOne("faDisposalAtchDAO.selectFaDisposalAtch", vo);
	}

	/**
	 * 자산처분 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectFaDisposalAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faDisposalAtchDAO.selectFaDisposalAtchList", searchVO);
	}

	/**
	 * 자산처분 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 첨부 총 갯수
	 * @exception
	 */
	public int selectFaDisposalAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faDisposalAtchDAO.selectFaDisposalAtchListTotCnt", searchVO);
	}

}
