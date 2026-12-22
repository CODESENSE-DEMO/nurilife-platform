package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArSuspenseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArSuspenseHistDAO.java
 * @Description : 가수금 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     권혁진         최초생성
 * @ 2024.11.04     임재현         CSR-2024-0333 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arSuspenseHistDAO")
public class ArSuspenseHistDAO extends EgovAbstractMapper {

	/**
	 * 가수금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseHistVO
	 * @exception Exception
	 */
	public void insertArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		insert("arSuspenseHistDAO.insertArSuspenseHist", vo);
	}

	/**
	 * 가수금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseHistVO
	 * @exception Exception
	 */
	public void updateArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		update("arSuspenseHistDAO.updateArSuspenseHist", vo);
	}

	/**
	 * 가수금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseHistVO
	 * @exception Exception
	 */
	public void deleteArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		delete("arSuspenseHistDAO.deleteArSuspenseHist", vo);
	}

	/**
	 * 가수금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseHistVO
	 * @return 조회한 가수금 변경이력
	 * @exception Exception
	 */
	public ArSuspenseHistVO selectArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		return (ArSuspenseHistVO) selectOne("arSuspenseHistDAO.selectArSuspenseHist", vo);
	}

	/**
	 * 가수금 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectArSuspenseHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arSuspenseHistDAO.selectArSuspenseHistList", searchVO);
	}

	/**
	 * 가수금 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 변경이력 총 갯수
	 * @exception
	 */
	public int selectArSuspenseHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arSuspenseHistDAO.selectArSuspenseHistListTotCnt", searchVO);
	}

}
