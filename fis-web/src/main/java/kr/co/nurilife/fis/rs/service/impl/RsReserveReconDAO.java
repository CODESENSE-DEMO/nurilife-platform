package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsReserveReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsReserveReconDAO.java
 * @Description : 책임준비금 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsReserveReconDAO")
public class RsReserveReconDAO extends EgovAbstractMapper {

	/**
	 * 책임준비금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveReconVO
	 * @exception Exception
	 */
	public void insertRsReserveRecon(RsReserveReconVO vo) throws Exception {
		insert("rsReserveReconDAO.insertRsReserveRecon", vo);
	}

	/**
	 * 책임준비금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveReconVO
	 * @exception Exception
	 */
	public void updateRsReserveRecon(RsReserveReconVO vo) throws Exception {
		update("rsReserveReconDAO.updateRsReserveRecon", vo);
	}

	/**
	 * 책임준비금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveReconVO
	 * @exception Exception
	 */
	public void deleteRsReserveRecon(RsReserveReconVO vo) throws Exception {
		delete("rsReserveReconDAO.deleteRsReserveRecon", vo);
	}

	/**
	 * 책임준비금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveReconVO
	 * @return 조회한 책임준비금 대사
	 * @exception Exception
	 */
	public RsReserveReconVO selectRsReserveRecon(RsReserveReconVO vo) throws Exception {
		return (RsReserveReconVO) selectOne("rsReserveReconDAO.selectRsReserveRecon", vo);
	}

	/**
	 * 책임준비금 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 대사 목록
	 * @exception Exception
	 */
	public List<?> selectRsReserveReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsReserveReconDAO.selectRsReserveReconList", searchVO);
	}

	/**
	 * 책임준비금 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 대사 총 갯수
	 * @exception
	 */
	public int selectRsReserveReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsReserveReconDAO.selectRsReserveReconListTotCnt", searchVO);
	}

}
