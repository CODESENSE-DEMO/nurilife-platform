package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmSmsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmSmsDAO.java
 * @Description : 문자발송에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     장혜린         최초생성
 * @ 2014.07.26     장혜린         CSR-2014-0008 운영 오류 수정
 * @ 2018.11.08     신미경         CSR-2018-0706 조회조건 추가
 * @ 2018.12.10     조은비         CSR-2018-0276 운영 오류 수정
 * @ 2019.10.15     강민호         CSR-2019-0639 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smSmsDAO")
public class SmSmsDAO extends EgovAbstractMapper {

	/**
	 * 문자발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsVO
	 * @exception Exception
	 */
	public void insertSmSms(SmSmsVO vo) throws Exception {
		insert("smSmsDAO.insertSmSms", vo);
	}

	/**
	 * 문자발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsVO
	 * @exception Exception
	 */
	public void updateSmSms(SmSmsVO vo) throws Exception {
		update("smSmsDAO.updateSmSms", vo);
	}

	/**
	 * 문자발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsVO
	 * @exception Exception
	 */
	public void deleteSmSms(SmSmsVO vo) throws Exception {
		delete("smSmsDAO.deleteSmSms", vo);
	}

	/**
	 * 문자발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsVO
	 * @return 조회한 문자발송
	 * @exception Exception
	 */
	public SmSmsVO selectSmSms(SmSmsVO vo) throws Exception {
		return (SmSmsVO) selectOne("smSmsDAO.selectSmSms", vo);
	}

	/**
	 * 문자발송 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 목록
	 * @exception Exception
	 */
	public List<?> selectSmSmsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smSmsDAO.selectSmSmsList", searchVO);
	}

	/**
	 * 문자발송 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 총 갯수
	 * @exception
	 */
	public int selectSmSmsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smSmsDAO.selectSmSmsListTotCnt", searchVO);
	}

}
