package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbIvrFlowDtlDAO.java
 * @Description : ARS시나리오 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     이정민         최초생성
 * @ 2014.08.24     서준호         CSR-2014-0228 조회조건 추가
 * @ 2016.05.11     임재현         CSR-2016-0878 컬럼 추가에 따른 수정
 * @ 2024.04.19     서준호         CSR-2024-0012 검색조건 기본값 변경
 * @ 2024.05.11     신미경         CSR-2024-0447 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbIvrFlowDtlDAO")
public class CbIvrFlowDtlDAO extends EgovAbstractMapper {

	/**
	 * ARS시나리오 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowDtlVO
	 * @exception Exception
	 */
	public void insertCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception {
		insert("cbIvrFlowDtlDAO.insertCbIvrFlowDtl", vo);
	}

	/**
	 * ARS시나리오 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowDtlVO
	 * @exception Exception
	 */
	public void updateCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception {
		update("cbIvrFlowDtlDAO.updateCbIvrFlowDtl", vo);
	}

	/**
	 * ARS시나리오 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowDtlVO
	 * @exception Exception
	 */
	public void deleteCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception {
		delete("cbIvrFlowDtlDAO.deleteCbIvrFlowDtl", vo);
	}

	/**
	 * ARS시나리오 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowDtlVO
	 * @return 조회한 ARS시나리오 상세
	 * @exception Exception
	 */
	public CbIvrFlowDtlVO selectCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception {
		return (CbIvrFlowDtlVO) selectOne("cbIvrFlowDtlDAO.selectCbIvrFlowDtl", vo);
	}

	/**
	 * ARS시나리오 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 상세 목록
	 * @exception Exception
	 */
	public List<?> selectCbIvrFlowDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbIvrFlowDtlDAO.selectCbIvrFlowDtlList", searchVO);
	}

	/**
	 * ARS시나리오 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 상세 총 갯수
	 * @exception
	 */
	public int selectCbIvrFlowDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbIvrFlowDtlDAO.selectCbIvrFlowDtlListTotCnt", searchVO);
	}

}
