package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmDmVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmDmDAO.java
 * @Description : 우편발송에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     임재현         최초생성
 * @ 2015.03.01     한승우         CSR-2015-0511 검색조건 기본값 변경
 * @ 2019.09.12     최동욱         CSR-2019-0372 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smDmDAO")
public class SmDmDAO extends EgovAbstractMapper {

	/**
	 * 우편발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmVO
	 * @exception Exception
	 */
	public void insertSmDm(SmDmVO vo) throws Exception {
		insert("smDmDAO.insertSmDm", vo);
	}

	/**
	 * 우편발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmVO
	 * @exception Exception
	 */
	public void updateSmDm(SmDmVO vo) throws Exception {
		update("smDmDAO.updateSmDm", vo);
	}

	/**
	 * 우편발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmVO
	 * @exception Exception
	 */
	public void deleteSmDm(SmDmVO vo) throws Exception {
		delete("smDmDAO.deleteSmDm", vo);
	}

	/**
	 * 우편발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmVO
	 * @return 조회한 우편발송
	 * @exception Exception
	 */
	public SmDmVO selectSmDm(SmDmVO vo) throws Exception {
		return (SmDmVO) selectOne("smDmDAO.selectSmDm", vo);
	}

	/**
	 * 우편발송 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 목록
	 * @exception Exception
	 */
	public List<?> selectSmDmList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smDmDAO.selectSmDmList", searchVO);
	}

	/**
	 * 우편발송 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 총 갯수
	 * @exception
	 */
	public int selectSmDmListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smDmDAO.selectSmDmListTotCnt", searchVO);
	}

}
