package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcRemedyAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcRemedyAprvDAO.java
 * @Description : 개선과제 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     윤태식         최초생성
 * @ 2014.01.12     임재현         CSR-2014-0508 운영 오류 수정
 * @ 2014.02.23     최동욱         CSR-2014-0122 차세대 전환 대응
 * @ 2022.11.10     권혁진         CSR-2022-0245 차세대 전환 대응
 * @ 2023.03.26     박지영         CSR-2023-0053 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcRemedyAprvDAO")
public class VcRemedyAprvDAO extends EgovAbstractMapper {

	/**
	 * 개선과제 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyAprvVO
	 * @exception Exception
	 */
	public void insertVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		insert("vcRemedyAprvDAO.insertVcRemedyAprv", vo);
	}

	/**
	 * 개선과제 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyAprvVO
	 * @exception Exception
	 */
	public void updateVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		update("vcRemedyAprvDAO.updateVcRemedyAprv", vo);
	}

	/**
	 * 개선과제 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyAprvVO
	 * @exception Exception
	 */
	public void deleteVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		delete("vcRemedyAprvDAO.deleteVcRemedyAprv", vo);
	}

	/**
	 * 개선과제 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyAprvVO
	 * @return 조회한 개선과제 결재
	 * @exception Exception
	 */
	public VcRemedyAprvVO selectVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		return (VcRemedyAprvVO) selectOne("vcRemedyAprvDAO.selectVcRemedyAprv", vo);
	}

	/**
	 * 개선과제 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 결재 목록
	 * @exception Exception
	 */
	public List<?> selectVcRemedyAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcRemedyAprvDAO.selectVcRemedyAprvList", searchVO);
	}

	/**
	 * 개선과제 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 결재 총 갯수
	 * @exception
	 */
	public int selectVcRemedyAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcRemedyAprvDAO.selectVcRemedyAprvListTotCnt", searchVO);
	}

}
