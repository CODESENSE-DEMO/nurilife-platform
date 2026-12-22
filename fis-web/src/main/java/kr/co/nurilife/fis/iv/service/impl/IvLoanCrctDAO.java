package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvLoanCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvLoanCrctDAO.java
 * @Description : 대출자산 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     오지은         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivLoanCrctDAO")
public class IvLoanCrctDAO extends EgovAbstractMapper {

	/**
	 * 대출자산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanCrctVO
	 * @exception Exception
	 */
	public void insertIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		insert("ivLoanCrctDAO.insertIvLoanCrct", vo);
	}

	/**
	 * 대출자산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanCrctVO
	 * @exception Exception
	 */
	public void updateIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		update("ivLoanCrctDAO.updateIvLoanCrct", vo);
	}

	/**
	 * 대출자산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanCrctVO
	 * @exception Exception
	 */
	public void deleteIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		delete("ivLoanCrctDAO.deleteIvLoanCrct", vo);
	}

	/**
	 * 대출자산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanCrctVO
	 * @return 조회한 대출자산 정정
	 * @exception Exception
	 */
	public IvLoanCrctVO selectIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		return (IvLoanCrctVO) selectOne("ivLoanCrctDAO.selectIvLoanCrct", vo);
	}

	/**
	 * 대출자산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 정정 목록
	 * @exception Exception
	 */
	public List<?> selectIvLoanCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivLoanCrctDAO.selectIvLoanCrctList", searchVO);
	}

	/**
	 * 대출자산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 정정 총 갯수
	 * @exception
	 */
	public int selectIvLoanCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivLoanCrctDAO.selectIvLoanCrctListTotCnt", searchVO);
	}

}
