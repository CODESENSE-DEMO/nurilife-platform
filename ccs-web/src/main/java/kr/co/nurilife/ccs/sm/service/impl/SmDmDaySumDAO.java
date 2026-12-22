package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmDmDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmDmDaySumDAO.java
 * @Description : 우편발송 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     장혜린         최초생성
 * @ 2016.01.10     이정민         CSR-2016-0301 불필요 로그 정리
 * @ 2016.02.26     임재현         CSR-2016-0291 상품 개정 반영
 * @ 2016.11.17     권혁진         CSR-2016-0599 상품 개정 반영
 * @ 2019.01.04     권혁진         CSR-2019-0550 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smDmDaySumDAO")
public class SmDmDaySumDAO extends EgovAbstractMapper {

	/**
	 * 우편발송 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmDaySumVO
	 * @exception Exception
	 */
	public void insertSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		insert("smDmDaySumDAO.insertSmDmDaySum", vo);
	}

	/**
	 * 우편발송 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmDaySumVO
	 * @exception Exception
	 */
	public void updateSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		update("smDmDaySumDAO.updateSmDmDaySum", vo);
	}

	/**
	 * 우편발송 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmDaySumVO
	 * @exception Exception
	 */
	public void deleteSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		delete("smDmDaySumDAO.deleteSmDmDaySum", vo);
	}

	/**
	 * 우편발송 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmDaySumVO
	 * @return 조회한 우편발송 일집계
	 * @exception Exception
	 */
	public SmDmDaySumVO selectSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		return (SmDmDaySumVO) selectOne("smDmDaySumDAO.selectSmDmDaySum", vo);
	}

	/**
	 * 우편발송 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectSmDmDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smDmDaySumDAO.selectSmDmDaySumList", searchVO);
	}

	/**
	 * 우편발송 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 일집계 총 갯수
	 * @exception
	 */
	public int selectSmDmDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smDmDaySumDAO.selectSmDmDaySumListTotCnt", searchVO);
	}

}
