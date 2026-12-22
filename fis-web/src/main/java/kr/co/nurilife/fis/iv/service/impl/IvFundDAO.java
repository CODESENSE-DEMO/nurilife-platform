package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvFundVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvFundDAO.java
 * @Description : 수익증권에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     권혁진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivFundDAO")
public class IvFundDAO extends EgovAbstractMapper {

	/**
	 * 수익증권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundVO
	 * @exception Exception
	 */
	public void insertIvFund(IvFundVO vo) throws Exception {
		insert("ivFundDAO.insertIvFund", vo);
	}

	/**
	 * 수익증권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundVO
	 * @exception Exception
	 */
	public void updateIvFund(IvFundVO vo) throws Exception {
		update("ivFundDAO.updateIvFund", vo);
	}

	/**
	 * 수익증권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundVO
	 * @exception Exception
	 */
	public void deleteIvFund(IvFundVO vo) throws Exception {
		delete("ivFundDAO.deleteIvFund", vo);
	}

	/**
	 * 수익증권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundVO
	 * @return 조회한 수익증권
	 * @exception Exception
	 */
	public IvFundVO selectIvFund(IvFundVO vo) throws Exception {
		return (IvFundVO) selectOne("ivFundDAO.selectIvFund", vo);
	}

	/**
	 * 수익증권 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 목록
	 * @exception Exception
	 */
	public List<?> selectIvFundList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivFundDAO.selectIvFundList", searchVO);
	}

	/**
	 * 수익증권 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 총 갯수
	 * @exception
	 */
	public int selectIvFundListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivFundDAO.selectIvFundListTotCnt", searchVO);
	}

}
