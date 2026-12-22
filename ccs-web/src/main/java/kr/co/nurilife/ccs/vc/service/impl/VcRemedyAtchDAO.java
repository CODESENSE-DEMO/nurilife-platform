package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcRemedyAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcRemedyAtchDAO.java
 * @Description : 개선과제 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     윤태식         최초생성
 * @ 2016.05.05     정수진         CSR-2016-0335 조회조건 추가
 * @ 2017.10.02     박지영         CSR-2017-0121 정렬순서 변경
 * @ 2018.04.27     최동욱         CSR-2018-0426 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcRemedyAtchDAO")
public class VcRemedyAtchDAO extends EgovAbstractMapper {

	/**
	 * 개선과제 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyAtchVO
	 * @exception Exception
	 */
	public void insertVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		insert("vcRemedyAtchDAO.insertVcRemedyAtch", vo);
	}

	/**
	 * 개선과제 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyAtchVO
	 * @exception Exception
	 */
	public void updateVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		update("vcRemedyAtchDAO.updateVcRemedyAtch", vo);
	}

	/**
	 * 개선과제 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyAtchVO
	 * @exception Exception
	 */
	public void deleteVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		delete("vcRemedyAtchDAO.deleteVcRemedyAtch", vo);
	}

	/**
	 * 개선과제 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyAtchVO
	 * @return 조회한 개선과제 첨부
	 * @exception Exception
	 */
	public VcRemedyAtchVO selectVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		return (VcRemedyAtchVO) selectOne("vcRemedyAtchDAO.selectVcRemedyAtch", vo);
	}

	/**
	 * 개선과제 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectVcRemedyAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcRemedyAtchDAO.selectVcRemedyAtchList", searchVO);
	}

	/**
	 * 개선과제 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 첨부 총 갯수
	 * @exception
	 */
	public int selectVcRemedyAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcRemedyAtchDAO.selectVcRemedyAtchListTotCnt", searchVO);
	}

}
