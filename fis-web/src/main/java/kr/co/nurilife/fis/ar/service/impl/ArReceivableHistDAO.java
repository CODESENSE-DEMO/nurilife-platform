package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArReceivableHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArReceivableHistDAO.java
 * @Description : 미수채권 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     장혜린         최초생성
 * @ 2013.09.17     서준호         CSR-2013-0337 화면 항목 변경
 * @ 2020.03.16     장혜린         CSR-2020-0434 불필요 로그 정리
 * @ 2021.08.13     장혜린         CSR-2021-0017 컬럼 추가에 따른 수정
 * @ 2023.11.16     권혁진         CSR-2023-0278 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arReceivableHistDAO")
public class ArReceivableHistDAO extends EgovAbstractMapper {

	/**
	 * 미수채권 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableHistVO
	 * @exception Exception
	 */
	public void insertArReceivableHist(ArReceivableHistVO vo) throws Exception {
		insert("arReceivableHistDAO.insertArReceivableHist", vo);
	}

	/**
	 * 미수채권 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableHistVO
	 * @exception Exception
	 */
	public void updateArReceivableHist(ArReceivableHistVO vo) throws Exception {
		update("arReceivableHistDAO.updateArReceivableHist", vo);
	}

	/**
	 * 미수채권 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableHistVO
	 * @exception Exception
	 */
	public void deleteArReceivableHist(ArReceivableHistVO vo) throws Exception {
		delete("arReceivableHistDAO.deleteArReceivableHist", vo);
	}

	/**
	 * 미수채권 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableHistVO
	 * @return 조회한 미수채권 변경이력
	 * @exception Exception
	 */
	public ArReceivableHistVO selectArReceivableHist(ArReceivableHistVO vo) throws Exception {
		return (ArReceivableHistVO) selectOne("arReceivableHistDAO.selectArReceivableHist", vo);
	}

	/**
	 * 미수채권 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectArReceivableHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arReceivableHistDAO.selectArReceivableHistList", searchVO);
	}

	/**
	 * 미수채권 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 변경이력 총 갯수
	 * @exception
	 */
	public int selectArReceivableHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arReceivableHistDAO.selectArReceivableHistListTotCnt", searchVO);
	}

}
