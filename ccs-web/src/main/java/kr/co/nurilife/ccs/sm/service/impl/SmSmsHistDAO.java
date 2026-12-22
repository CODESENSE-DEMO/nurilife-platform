package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmSmsHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmSmsHistDAO.java
 * @Description : 문자발송 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     임재현         최초생성
 * @ 2018.05.09     박지영         CSR-2018-0580 차세대 전환 대응
 * @ 2024.07.20     장혜린         CSR-2024-0184 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smSmsHistDAO")
public class SmSmsHistDAO extends EgovAbstractMapper {

	/**
	 * 문자발송 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsHistVO
	 * @exception Exception
	 */
	public void insertSmSmsHist(SmSmsHistVO vo) throws Exception {
		insert("smSmsHistDAO.insertSmSmsHist", vo);
	}

	/**
	 * 문자발송 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsHistVO
	 * @exception Exception
	 */
	public void updateSmSmsHist(SmSmsHistVO vo) throws Exception {
		update("smSmsHistDAO.updateSmSmsHist", vo);
	}

	/**
	 * 문자발송 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsHistVO
	 * @exception Exception
	 */
	public void deleteSmSmsHist(SmSmsHistVO vo) throws Exception {
		delete("smSmsHistDAO.deleteSmSmsHist", vo);
	}

	/**
	 * 문자발송 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsHistVO
	 * @return 조회한 문자발송 변경이력
	 * @exception Exception
	 */
	public SmSmsHistVO selectSmSmsHist(SmSmsHistVO vo) throws Exception {
		return (SmSmsHistVO) selectOne("smSmsHistDAO.selectSmSmsHist", vo);
	}

	/**
	 * 문자발송 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectSmSmsHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smSmsHistDAO.selectSmSmsHistList", searchVO);
	}

	/**
	 * 문자발송 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 변경이력 총 갯수
	 * @exception
	 */
	public int selectSmSmsHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smSmsHistDAO.selectSmSmsHistListTotCnt", searchVO);
	}

}
