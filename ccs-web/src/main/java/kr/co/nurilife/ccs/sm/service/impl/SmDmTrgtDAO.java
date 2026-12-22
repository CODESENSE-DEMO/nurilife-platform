package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmDmTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmDmTrgtDAO.java
 * @Description : 우편발송 처리대상에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     장혜린         최초생성
 * @ 2017.04.22     장혜린         CSR-2017-0391 페이징 오류 수정
 * @ 2023.02.10     정수진         CSR-2023-0054 예외처리 보완
 * @ 2024.05.12     신미경         CSR-2024-0093 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smDmTrgtDAO")
public class SmDmTrgtDAO extends EgovAbstractMapper {

	/**
	 * 우편발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmTrgtVO
	 * @exception Exception
	 */
	public void insertSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		insert("smDmTrgtDAO.insertSmDmTrgt", vo);
	}

	/**
	 * 우편발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmTrgtVO
	 * @exception Exception
	 */
	public void updateSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		update("smDmTrgtDAO.updateSmDmTrgt", vo);
	}

	/**
	 * 우편발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmTrgtVO
	 * @exception Exception
	 */
	public void deleteSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		delete("smDmTrgtDAO.deleteSmDmTrgt", vo);
	}

	/**
	 * 우편발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmTrgtVO
	 * @return 조회한 우편발송 처리대상
	 * @exception Exception
	 */
	public SmDmTrgtVO selectSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		return (SmDmTrgtVO) selectOne("smDmTrgtDAO.selectSmDmTrgt", vo);
	}

	/**
	 * 우편발송 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 처리대상 목록
	 * @exception Exception
	 */
	public List<?> selectSmDmTrgtList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smDmTrgtDAO.selectSmDmTrgtList", searchVO);
	}

	/**
	 * 우편발송 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 처리대상 총 갯수
	 * @exception
	 */
	public int selectSmDmTrgtListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smDmTrgtDAO.selectSmDmTrgtListTotCnt", searchVO);
	}

}
