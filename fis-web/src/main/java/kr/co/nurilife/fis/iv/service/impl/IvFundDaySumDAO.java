package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvFundDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvFundDaySumDAO.java
 * @Description : 수익증권 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     황보람         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivFundDaySumDAO")
public class IvFundDaySumDAO extends EgovAbstractMapper {

	/**
	 * 수익증권 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundDaySumVO
	 * @exception Exception
	 */
	public void insertIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		insert("ivFundDaySumDAO.insertIvFundDaySum", vo);
	}

	/**
	 * 수익증권 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundDaySumVO
	 * @exception Exception
	 */
	public void updateIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		update("ivFundDaySumDAO.updateIvFundDaySum", vo);
	}

	/**
	 * 수익증권 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundDaySumVO
	 * @exception Exception
	 */
	public void deleteIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		delete("ivFundDaySumDAO.deleteIvFundDaySum", vo);
	}

	/**
	 * 수익증권 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundDaySumVO
	 * @return 조회한 수익증권 일집계
	 * @exception Exception
	 */
	public IvFundDaySumVO selectIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		return (IvFundDaySumVO) selectOne("ivFundDaySumDAO.selectIvFundDaySum", vo);
	}

	/**
	 * 수익증권 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectIvFundDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivFundDaySumDAO.selectIvFundDaySumList", searchVO);
	}

	/**
	 * 수익증권 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 일집계 총 갯수
	 * @exception
	 */
	public int selectIvFundDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivFundDaySumDAO.selectIvFundDaySumListTotCnt", searchVO);
	}

}
