package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmSmsDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmSmsDaySumDAO.java
 * @Description : 문자발송 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smSmsDaySumDAO")
public class SmSmsDaySumDAO extends EgovAbstractMapper {

	/**
	 * 문자발송 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsDaySumVO
	 * @exception Exception
	 */
	public void insertSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		insert("smSmsDaySumDAO.insertSmSmsDaySum", vo);
	}

	/**
	 * 문자발송 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsDaySumVO
	 * @exception Exception
	 */
	public void updateSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		update("smSmsDaySumDAO.updateSmSmsDaySum", vo);
	}

	/**
	 * 문자발송 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsDaySumVO
	 * @exception Exception
	 */
	public void deleteSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		delete("smSmsDaySumDAO.deleteSmSmsDaySum", vo);
	}

	/**
	 * 문자발송 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsDaySumVO
	 * @return 조회한 문자발송 일집계
	 * @exception Exception
	 */
	public SmSmsDaySumVO selectSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		return (SmSmsDaySumVO) selectOne("smSmsDaySumDAO.selectSmSmsDaySum", vo);
	}

	/**
	 * 문자발송 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectSmSmsDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smSmsDaySumDAO.selectSmSmsDaySumList", searchVO);
	}

	/**
	 * 문자발송 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 일집계 총 갯수
	 * @exception
	 */
	public int selectSmSmsDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smSmsDaySumDAO.selectSmSmsDaySumListTotCnt", searchVO);
	}

}
