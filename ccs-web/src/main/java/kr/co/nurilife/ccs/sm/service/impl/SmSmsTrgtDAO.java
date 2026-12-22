package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmSmsTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmSmsTrgtDAO.java
 * @Description : 문자발송 처리대상에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     윤태식         최초생성
 * @ 2014.05.24     윤태식         CSR-2014-0111 상품 개정 반영
 * @ 2019.04.02     조은비         CSR-2019-0200 상품 개정 반영
 * @ 2021.02.23     최동욱         CSR-2021-0390 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smSmsTrgtDAO")
public class SmSmsTrgtDAO extends EgovAbstractMapper {

	/**
	 * 문자발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsTrgtVO
	 * @exception Exception
	 */
	public void insertSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		insert("smSmsTrgtDAO.insertSmSmsTrgt", vo);
	}

	/**
	 * 문자발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsTrgtVO
	 * @exception Exception
	 */
	public void updateSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		update("smSmsTrgtDAO.updateSmSmsTrgt", vo);
	}

	/**
	 * 문자발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsTrgtVO
	 * @exception Exception
	 */
	public void deleteSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		delete("smSmsTrgtDAO.deleteSmSmsTrgt", vo);
	}

	/**
	 * 문자발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsTrgtVO
	 * @return 조회한 문자발송 처리대상
	 * @exception Exception
	 */
	public SmSmsTrgtVO selectSmSmsTrgt(SmSmsTrgtVO vo) throws Exception {
		return (SmSmsTrgtVO) selectOne("smSmsTrgtDAO.selectSmSmsTrgt", vo);
	}

	/**
	 * 문자발송 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 처리대상 목록
	 * @exception Exception
	 */
	public List<?> selectSmSmsTrgtList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smSmsTrgtDAO.selectSmSmsTrgtList", searchVO);
	}

	/**
	 * 문자발송 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 처리대상 총 갯수
	 * @exception
	 */
	public int selectSmSmsTrgtListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smSmsTrgtDAO.selectSmSmsTrgtListTotCnt", searchVO);
	}

}
