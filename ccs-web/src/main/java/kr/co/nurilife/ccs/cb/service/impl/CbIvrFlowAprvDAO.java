package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbIvrFlowAprvDAO.java
 * @Description : ARS시나리오 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     한승우         최초생성
 * @ 2015.04.18     신미경         CSR-2015-0178 차세대 전환 대응
 * @ 2020.09.23     서준호         CSR-2020-0026 페이징 오류 수정
 * @ 2022.11.26     권혁진         CSR-2022-0609 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbIvrFlowAprvDAO")
public class CbIvrFlowAprvDAO extends EgovAbstractMapper {

	/**
	 * ARS시나리오 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowAprvVO
	 * @exception Exception
	 */
	public void insertCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception {
		insert("cbIvrFlowAprvDAO.insertCbIvrFlowAprv", vo);
	}

	/**
	 * ARS시나리오 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowAprvVO
	 * @exception Exception
	 */
	public void updateCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception {
		update("cbIvrFlowAprvDAO.updateCbIvrFlowAprv", vo);
	}

	/**
	 * ARS시나리오 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowAprvVO
	 * @exception Exception
	 */
	public void deleteCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception {
		delete("cbIvrFlowAprvDAO.deleteCbIvrFlowAprv", vo);
	}

	/**
	 * ARS시나리오 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowAprvVO
	 * @return 조회한 ARS시나리오 결재
	 * @exception Exception
	 */
	public CbIvrFlowAprvVO selectCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception {
		return (CbIvrFlowAprvVO) selectOne("cbIvrFlowAprvDAO.selectCbIvrFlowAprv", vo);
	}

	/**
	 * ARS시나리오 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 결재 목록
	 * @exception Exception
	 */
	public List<?> selectCbIvrFlowAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbIvrFlowAprvDAO.selectCbIvrFlowAprvList", searchVO);
	}

	/**
	 * ARS시나리오 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 결재 총 갯수
	 * @exception
	 */
	public int selectCbIvrFlowAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbIvrFlowAprvDAO.selectCbIvrFlowAprvListTotCnt", searchVO);
	}

}
