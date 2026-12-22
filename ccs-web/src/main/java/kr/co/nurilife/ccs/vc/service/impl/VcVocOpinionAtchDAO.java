package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcVocOpinionAtchDAO.java
 * @Description : 고객의소리 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     신미경         최초생성
 * @ 2014.06.23     권혁진         CSR-2014-0649 금감원 지적사항 반영
 * @ 2017.01.01     박지영         CSR-2017-0202 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcVocOpinionAtchDAO")
public class VcVocOpinionAtchDAO extends EgovAbstractMapper {

	/**
	 * 고객의소리 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionAtchVO
	 * @exception Exception
	 */
	public void insertVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		insert("vcVocOpinionAtchDAO.insertVcVocOpinionAtch", vo);
	}

	/**
	 * 고객의소리 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionAtchVO
	 * @exception Exception
	 */
	public void updateVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		update("vcVocOpinionAtchDAO.updateVcVocOpinionAtch", vo);
	}

	/**
	 * 고객의소리 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionAtchVO
	 * @exception Exception
	 */
	public void deleteVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		delete("vcVocOpinionAtchDAO.deleteVcVocOpinionAtch", vo);
	}

	/**
	 * 고객의소리 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionAtchVO
	 * @return 조회한 고객의소리 첨부
	 * @exception Exception
	 */
	public VcVocOpinionAtchVO selectVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		return (VcVocOpinionAtchVO) selectOne("vcVocOpinionAtchDAO.selectVcVocOpinionAtch", vo);
	}

	/**
	 * 고객의소리 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectVcVocOpinionAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcVocOpinionAtchDAO.selectVcVocOpinionAtchList", searchVO);
	}

	/**
	 * 고객의소리 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 첨부 총 갯수
	 * @exception
	 */
	public int selectVcVocOpinionAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcVocOpinionAtchDAO.selectVcVocOpinionAtchListTotCnt", searchVO);
	}

}
