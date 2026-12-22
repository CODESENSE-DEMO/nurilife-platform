package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcComplaintDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcComplaintDtlDAO.java
 * @Description : 민원 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     윤태식         최초생성
 * @ 2015.04.26     장혜린         CSR-2015-0850 화면 항목 변경
 * @ 2018.01.25     김성훈         CSR-2018-0336 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcComplaintDtlDAO")
public class VcComplaintDtlDAO extends EgovAbstractMapper {

	/**
	 * 민원 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintDtlVO
	 * @exception Exception
	 */
	public void insertVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		insert("vcComplaintDtlDAO.insertVcComplaintDtl", vo);
	}

	/**
	 * 민원 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintDtlVO
	 * @exception Exception
	 */
	public void updateVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		update("vcComplaintDtlDAO.updateVcComplaintDtl", vo);
	}

	/**
	 * 민원 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintDtlVO
	 * @exception Exception
	 */
	public void deleteVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		delete("vcComplaintDtlDAO.deleteVcComplaintDtl", vo);
	}

	/**
	 * 민원 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintDtlVO
	 * @return 조회한 민원 상세
	 * @exception Exception
	 */
	public VcComplaintDtlVO selectVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		return (VcComplaintDtlVO) selectOne("vcComplaintDtlDAO.selectVcComplaintDtl", vo);
	}

	/**
	 * 민원 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 상세 목록
	 * @exception Exception
	 */
	public List<?> selectVcComplaintDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcComplaintDtlDAO.selectVcComplaintDtlList", searchVO);
	}

	/**
	 * 민원 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 상세 총 갯수
	 * @exception
	 */
	public int selectVcComplaintDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcComplaintDtlDAO.selectVcComplaintDtlListTotCnt", searchVO);
	}

}
