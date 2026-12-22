package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcDisputeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcDisputeHistDAO.java
 * @Description : 분쟁조정 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     정수진         최초생성
 * @ 2017.06.22     황보람         CSR-2017-0074 페이징 오류 수정
 * @ 2019.09.01     윤태식         CSR-2019-0487 금감원 지적사항 반영
 * @ 2019.09.21     정수진         CSR-2019-0277 신규 상품 대응
 * @ 2023.09.22     이정민         CSR-2023-0398 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcDisputeHistDAO")
public class VcDisputeHistDAO extends EgovAbstractMapper {

	/**
	 * 분쟁조정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeHistVO
	 * @exception Exception
	 */
	public void insertVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		insert("vcDisputeHistDAO.insertVcDisputeHist", vo);
	}

	/**
	 * 분쟁조정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeHistVO
	 * @exception Exception
	 */
	public void updateVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		update("vcDisputeHistDAO.updateVcDisputeHist", vo);
	}

	/**
	 * 분쟁조정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeHistVO
	 * @exception Exception
	 */
	public void deleteVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		delete("vcDisputeHistDAO.deleteVcDisputeHist", vo);
	}

	/**
	 * 분쟁조정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeHistVO
	 * @return 조회한 분쟁조정 변경이력
	 * @exception Exception
	 */
	public VcDisputeHistVO selectVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		return (VcDisputeHistVO) selectOne("vcDisputeHistDAO.selectVcDisputeHist", vo);
	}

	/**
	 * 분쟁조정 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectVcDisputeHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcDisputeHistDAO.selectVcDisputeHistList", searchVO);
	}

	/**
	 * 분쟁조정 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 변경이력 총 갯수
	 * @exception
	 */
	public int selectVcDisputeHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcDisputeHistDAO.selectVcDisputeHistListTotCnt", searchVO);
	}

}
