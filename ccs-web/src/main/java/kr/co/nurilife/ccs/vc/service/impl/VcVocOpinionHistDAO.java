package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcVocOpinionHistDAO.java
 * @Description : 고객의소리 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     오지은         최초생성
 * @ 2017.09.02     장혜린         CSR-2017-0515 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcVocOpinionHistDAO")
public class VcVocOpinionHistDAO extends EgovAbstractMapper {

	/**
	 * 고객의소리 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionHistVO
	 * @exception Exception
	 */
	public void insertVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		insert("vcVocOpinionHistDAO.insertVcVocOpinionHist", vo);
	}

	/**
	 * 고객의소리 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionHistVO
	 * @exception Exception
	 */
	public void updateVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		update("vcVocOpinionHistDAO.updateVcVocOpinionHist", vo);
	}

	/**
	 * 고객의소리 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionHistVO
	 * @exception Exception
	 */
	public void deleteVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		delete("vcVocOpinionHistDAO.deleteVcVocOpinionHist", vo);
	}

	/**
	 * 고객의소리 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionHistVO
	 * @return 조회한 고객의소리 변경이력
	 * @exception Exception
	 */
	public VcVocOpinionHistVO selectVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		return (VcVocOpinionHistVO) selectOne("vcVocOpinionHistDAO.selectVcVocOpinionHist", vo);
	}

	/**
	 * 고객의소리 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectVcVocOpinionHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcVocOpinionHistDAO.selectVcVocOpinionHistList", searchVO);
	}

	/**
	 * 고객의소리 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 변경이력 총 갯수
	 * @exception
	 */
	public int selectVcVocOpinionHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcVocOpinionHistDAO.selectVcVocOpinionHistListTotCnt", searchVO);
	}

}
