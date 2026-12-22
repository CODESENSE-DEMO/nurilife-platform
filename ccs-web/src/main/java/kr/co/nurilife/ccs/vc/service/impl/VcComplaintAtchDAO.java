package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcComplaintAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcComplaintAtchDAO.java
 * @Description : 민원 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     강민호         최초생성
 * @ 2016.08.12     박지영         CSR-2016-0850 성능 개선(인덱스 힌트 추가)
 * @ 2018.05.13     임재현         CSR-2018-0815 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcComplaintAtchDAO")
public class VcComplaintAtchDAO extends EgovAbstractMapper {

	/**
	 * 민원 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintAtchVO
	 * @exception Exception
	 */
	public void insertVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		insert("vcComplaintAtchDAO.insertVcComplaintAtch", vo);
	}

	/**
	 * 민원 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintAtchVO
	 * @exception Exception
	 */
	public void updateVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		update("vcComplaintAtchDAO.updateVcComplaintAtch", vo);
	}

	/**
	 * 민원 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintAtchVO
	 * @exception Exception
	 */
	public void deleteVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		delete("vcComplaintAtchDAO.deleteVcComplaintAtch", vo);
	}

	/**
	 * 민원 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAtchVO
	 * @return 조회한 민원 첨부
	 * @exception Exception
	 */
	public VcComplaintAtchVO selectVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		return (VcComplaintAtchVO) selectOne("vcComplaintAtchDAO.selectVcComplaintAtch", vo);
	}

	/**
	 * 민원 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectVcComplaintAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcComplaintAtchDAO.selectVcComplaintAtchList", searchVO);
	}

	/**
	 * 민원 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 첨부 총 갯수
	 * @exception
	 */
	public int selectVcComplaintAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcComplaintAtchDAO.selectVcComplaintAtchListTotCnt", searchVO);
	}

}
