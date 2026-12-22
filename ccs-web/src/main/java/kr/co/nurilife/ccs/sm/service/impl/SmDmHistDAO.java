package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmDmHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmDmHistDAO.java
 * @Description : 우편발송 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smDmHistDAO")
public class SmDmHistDAO extends EgovAbstractMapper {

	/**
	 * 우편발송 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmHistVO
	 * @exception Exception
	 */
	public void insertSmDmHist(SmDmHistVO vo) throws Exception {
		insert("smDmHistDAO.insertSmDmHist", vo);
	}

	/**
	 * 우편발송 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmHistVO
	 * @exception Exception
	 */
	public void updateSmDmHist(SmDmHistVO vo) throws Exception {
		update("smDmHistDAO.updateSmDmHist", vo);
	}

	/**
	 * 우편발송 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmHistVO
	 * @exception Exception
	 */
	public void deleteSmDmHist(SmDmHistVO vo) throws Exception {
		delete("smDmHistDAO.deleteSmDmHist", vo);
	}

	/**
	 * 우편발송 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmHistVO
	 * @return 조회한 우편발송 변경이력
	 * @exception Exception
	 */
	public SmDmHistVO selectSmDmHist(SmDmHistVO vo) throws Exception {
		return (SmDmHistVO) selectOne("smDmHistDAO.selectSmDmHist", vo);
	}

	/**
	 * 우편발송 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectSmDmHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smDmHistDAO.selectSmDmHistList", searchVO);
	}

	/**
	 * 우편발송 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 변경이력 총 갯수
	 * @exception
	 */
	public int selectSmDmHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smDmHistDAO.selectSmDmHistListTotCnt", searchVO);
	}

}
