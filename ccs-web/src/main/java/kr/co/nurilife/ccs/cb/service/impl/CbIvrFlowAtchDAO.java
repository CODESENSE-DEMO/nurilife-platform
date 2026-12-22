package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbIvrFlowAtchDAO.java
 * @Description : ARS시나리오 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     박지영         최초생성
 * @ 2015.11.23     한승우         CSR-2015-0309 상품 개정 반영
 * @ 2017.08.12     김성훈         CSR-2017-0544 예외처리 보완
 * @ 2018.05.25     한승우         CSR-2018-0691 화면 항목 변경
 * @ 2019.07.06     오지은         CSR-2019-0251 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbIvrFlowAtchDAO")
public class CbIvrFlowAtchDAO extends EgovAbstractMapper {

	/**
	 * ARS시나리오 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowAtchVO
	 * @exception Exception
	 */
	public void insertCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception {
		insert("cbIvrFlowAtchDAO.insertCbIvrFlowAtch", vo);
	}

	/**
	 * ARS시나리오 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowAtchVO
	 * @exception Exception
	 */
	public void updateCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception {
		update("cbIvrFlowAtchDAO.updateCbIvrFlowAtch", vo);
	}

	/**
	 * ARS시나리오 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowAtchVO
	 * @exception Exception
	 */
	public void deleteCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception {
		delete("cbIvrFlowAtchDAO.deleteCbIvrFlowAtch", vo);
	}

	/**
	 * ARS시나리오 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowAtchVO
	 * @return 조회한 ARS시나리오 첨부
	 * @exception Exception
	 */
	public CbIvrFlowAtchVO selectCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception {
		return (CbIvrFlowAtchVO) selectOne("cbIvrFlowAtchDAO.selectCbIvrFlowAtch", vo);
	}

	/**
	 * ARS시나리오 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectCbIvrFlowAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbIvrFlowAtchDAO.selectCbIvrFlowAtchList", searchVO);
	}

	/**
	 * ARS시나리오 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 첨부 총 갯수
	 * @exception
	 */
	public int selectCbIvrFlowAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbIvrFlowAtchDAO.selectCbIvrFlowAtchListTotCnt", searchVO);
	}

}
