package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcRemedyMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcRemedyMonClsDAO.java
 * @Description : 개선과제 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     김성훈         최초생성
 * @ 2015.03.24     강민호         CSR-2015-0295 금감원 지적사항 반영
 * @ 2015.09.21     권혁진         CSR-2015-0483 검색조건 기본값 변경
 * @ 2020.09.01     오지은         CSR-2020-0717 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcRemedyMonClsDAO")
public class VcRemedyMonClsDAO extends EgovAbstractMapper {

	/**
	 * 개선과제 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyMonClsVO
	 * @exception Exception
	 */
	public void insertVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		insert("vcRemedyMonClsDAO.insertVcRemedyMonCls", vo);
	}

	/**
	 * 개선과제 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyMonClsVO
	 * @exception Exception
	 */
	public void updateVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		update("vcRemedyMonClsDAO.updateVcRemedyMonCls", vo);
	}

	/**
	 * 개선과제 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyMonClsVO
	 * @exception Exception
	 */
	public void deleteVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		delete("vcRemedyMonClsDAO.deleteVcRemedyMonCls", vo);
	}

	/**
	 * 개선과제 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyMonClsVO
	 * @return 조회한 개선과제 월마감
	 * @exception Exception
	 */
	public VcRemedyMonClsVO selectVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		return (VcRemedyMonClsVO) selectOne("vcRemedyMonClsDAO.selectVcRemedyMonCls", vo);
	}

	/**
	 * 개선과제 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectVcRemedyMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcRemedyMonClsDAO.selectVcRemedyMonClsList", searchVO);
	}

	/**
	 * 개선과제 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 월마감 총 갯수
	 * @exception
	 */
	public int selectVcRemedyMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcRemedyMonClsDAO.selectVcRemedyMonClsListTotCnt", searchVO);
	}

}
