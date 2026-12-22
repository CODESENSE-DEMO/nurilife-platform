package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArSuspenseReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArSuspenseReconDAO.java
 * @Description : 가수금 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     박지영         최초생성
 * @ 2020.12.28     서준호         CSR-2020-0456 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arSuspenseReconDAO")
public class ArSuspenseReconDAO extends EgovAbstractMapper {

	/**
	 * 가수금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseReconVO
	 * @exception Exception
	 */
	public void insertArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		insert("arSuspenseReconDAO.insertArSuspenseRecon", vo);
	}

	/**
	 * 가수금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseReconVO
	 * @exception Exception
	 */
	public void updateArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		update("arSuspenseReconDAO.updateArSuspenseRecon", vo);
	}

	/**
	 * 가수금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseReconVO
	 * @exception Exception
	 */
	public void deleteArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		delete("arSuspenseReconDAO.deleteArSuspenseRecon", vo);
	}

	/**
	 * 가수금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseReconVO
	 * @return 조회한 가수금 대사
	 * @exception Exception
	 */
	public ArSuspenseReconVO selectArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		return (ArSuspenseReconVO) selectOne("arSuspenseReconDAO.selectArSuspenseRecon", vo);
	}

	/**
	 * 가수금 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 대사 목록
	 * @exception Exception
	 */
	public List<?> selectArSuspenseReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arSuspenseReconDAO.selectArSuspenseReconList", searchVO);
	}

	/**
	 * 가수금 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 대사 총 갯수
	 * @exception
	 */
	public int selectArSuspenseReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arSuspenseReconDAO.selectArSuspenseReconListTotCnt", searchVO);
	}

}
