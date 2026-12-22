package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbInCallDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbInCallDtlDAO.java
 * @Description : 인바운드콜 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     박지영         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbInCallDtlDAO")
public class CbInCallDtlDAO extends EgovAbstractMapper {

	/**
	 * 인바운드콜 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallDtlVO
	 * @exception Exception
	 */
	public void insertCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		insert("cbInCallDtlDAO.insertCbInCallDtl", vo);
	}

	/**
	 * 인바운드콜 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallDtlVO
	 * @exception Exception
	 */
	public void updateCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		update("cbInCallDtlDAO.updateCbInCallDtl", vo);
	}

	/**
	 * 인바운드콜 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallDtlVO
	 * @exception Exception
	 */
	public void deleteCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		delete("cbInCallDtlDAO.deleteCbInCallDtl", vo);
	}

	/**
	 * 인바운드콜 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDtlVO
	 * @return 조회한 인바운드콜 상세
	 * @exception Exception
	 */
	public CbInCallDtlVO selectCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		return (CbInCallDtlVO) selectOne("cbInCallDtlDAO.selectCbInCallDtl", vo);
	}

	/**
	 * 인바운드콜 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 상세 목록
	 * @exception Exception
	 */
	public List<?> selectCbInCallDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbInCallDtlDAO.selectCbInCallDtlList", searchVO);
	}

	/**
	 * 인바운드콜 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 상세 총 갯수
	 * @exception
	 */
	public int selectCbInCallDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbInCallDtlDAO.selectCbInCallDtlListTotCnt", searchVO);
	}

}
