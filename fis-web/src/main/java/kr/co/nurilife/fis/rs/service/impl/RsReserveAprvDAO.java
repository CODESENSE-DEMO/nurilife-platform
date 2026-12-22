package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsReserveAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsReserveAprvDAO.java
 * @Description : 책임준비금 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     임재현         최초생성
 * @ 2015.08.08     강민호         CSR-2015-0046 상품 개정 반영
 * @ 2021.01.14     서준호         CSR-2021-0291 화면 항목 변경
 * @ 2023.04.10     장혜린         CSR-2023-0846 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsReserveAprvDAO")
public class RsReserveAprvDAO extends EgovAbstractMapper {

	/**
	 * 책임준비금 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveAprvVO
	 * @exception Exception
	 */
	public void insertRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		insert("rsReserveAprvDAO.insertRsReserveAprv", vo);
	}

	/**
	 * 책임준비금 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveAprvVO
	 * @exception Exception
	 */
	public void updateRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		update("rsReserveAprvDAO.updateRsReserveAprv", vo);
	}

	/**
	 * 책임준비금 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveAprvVO
	 * @exception Exception
	 */
	public void deleteRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		delete("rsReserveAprvDAO.deleteRsReserveAprv", vo);
	}

	/**
	 * 책임준비금 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveAprvVO
	 * @return 조회한 책임준비금 결재
	 * @exception Exception
	 */
	public RsReserveAprvVO selectRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		return (RsReserveAprvVO) selectOne("rsReserveAprvDAO.selectRsReserveAprv", vo);
	}

	/**
	 * 책임준비금 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 결재 목록
	 * @exception Exception
	 */
	public List<?> selectRsReserveAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsReserveAprvDAO.selectRsReserveAprvList", searchVO);
	}

	/**
	 * 책임준비금 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 결재 총 갯수
	 * @exception
	 */
	public int selectRsReserveAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsReserveAprvDAO.selectRsReserveAprvListTotCnt", searchVO);
	}

}
