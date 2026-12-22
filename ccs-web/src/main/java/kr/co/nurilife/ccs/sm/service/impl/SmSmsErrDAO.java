package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmSmsErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmSmsErrDAO.java
 * @Description : 문자발송 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     권혁진         최초생성
 * @ 2014.11.02     강민호         CSR-2014-0762 불필요 로그 정리
 * @ 2014.11.10     황보람         CSR-2014-0875 권한 체크 추가
 * @ 2018.10.20     조은비         CSR-2018-0652 예외처리 보완
 * @ 2023.02.03     강민호         CSR-2023-0038 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smSmsErrDAO")
public class SmSmsErrDAO extends EgovAbstractMapper {

	/**
	 * 문자발송 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsErrVO
	 * @exception Exception
	 */
	public void insertSmSmsErr(SmSmsErrVO vo) throws Exception {
		insert("smSmsErrDAO.insertSmSmsErr", vo);
	}

	/**
	 * 문자발송 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsErrVO
	 * @exception Exception
	 */
	public void updateSmSmsErr(SmSmsErrVO vo) throws Exception {
		update("smSmsErrDAO.updateSmSmsErr", vo);
	}

	/**
	 * 문자발송 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsErrVO
	 * @exception Exception
	 */
	public void deleteSmSmsErr(SmSmsErrVO vo) throws Exception {
		delete("smSmsErrDAO.deleteSmSmsErr", vo);
	}

	/**
	 * 문자발송 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsErrVO
	 * @return 조회한 문자발송 오류
	 * @exception Exception
	 */
	public SmSmsErrVO selectSmSmsErr(SmSmsErrVO vo) throws Exception {
		return (SmSmsErrVO) selectOne("smSmsErrDAO.selectSmSmsErr", vo);
	}

	/**
	 * 문자발송 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 오류 목록
	 * @exception Exception
	 */
	public List<?> selectSmSmsErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smSmsErrDAO.selectSmSmsErrList", searchVO);
	}

	/**
	 * 문자발송 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 오류 총 갯수
	 * @exception
	 */
	public int selectSmSmsErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smSmsErrDAO.selectSmSmsErrListTotCnt", searchVO);
	}

}
