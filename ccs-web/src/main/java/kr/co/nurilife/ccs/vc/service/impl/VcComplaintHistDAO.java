package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcComplaintHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcComplaintHistDAO.java
 * @Description : 민원 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     서준호         최초생성
 * @ 2015.09.21     정수진         CSR-2015-0580 화면 항목 변경
 * @ 2017.11.03     박지영         CSR-2017-0523 성능 개선(인덱스 힌트 추가)
 * @ 2021.01.04     서준호         CSR-2021-0016 운영 오류 수정
 * @ 2021.05.09     최동욱         CSR-2021-0487 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcComplaintHistDAO")
public class VcComplaintHistDAO extends EgovAbstractMapper {

	/**
	 * 민원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintHistVO
	 * @exception Exception
	 */
	public void insertVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		insert("vcComplaintHistDAO.insertVcComplaintHist", vo);
	}

	/**
	 * 민원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintHistVO
	 * @exception Exception
	 */
	public void updateVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		update("vcComplaintHistDAO.updateVcComplaintHist", vo);
	}

	/**
	 * 민원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintHistVO
	 * @exception Exception
	 */
	public void deleteVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		delete("vcComplaintHistDAO.deleteVcComplaintHist", vo);
	}

	/**
	 * 민원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintHistVO
	 * @return 조회한 민원 변경이력
	 * @exception Exception
	 */
	public VcComplaintHistVO selectVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		return (VcComplaintHistVO) selectOne("vcComplaintHistDAO.selectVcComplaintHist", vo);
	}

	/**
	 * 민원 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectVcComplaintHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcComplaintHistDAO.selectVcComplaintHistList", searchVO);
	}

	/**
	 * 민원 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 변경이력 총 갯수
	 * @exception
	 */
	public int selectVcComplaintHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcComplaintHistDAO.selectVcComplaintHistListTotCnt", searchVO);
	}

}
