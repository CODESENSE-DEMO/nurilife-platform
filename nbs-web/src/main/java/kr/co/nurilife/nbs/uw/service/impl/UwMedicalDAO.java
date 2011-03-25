package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwMedicalVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwMedicalDAO.java
 * @Description : 건강검진에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.24     김성훈         최초생성
 * @ 2016.03.06     임재현         CSR-2016-0721 화면 항목 변경
 * @ 2019.01.22     장혜린         CSR-2019-0241 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwMedicalDAO")
public class UwMedicalDAO extends EgovAbstractMapper {

	/**
	 * 건강검진을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwMedicalVO
	 * @exception Exception
	 */
	public void insertUwMedical(UwMedicalVO vo) throws Exception {
		insert("uwMedicalDAO.insertUwMedical", vo);
	}

	/**
	 * 건강검진을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwMedicalVO
	 * @exception Exception
	 */
	public void updateUwMedical(UwMedicalVO vo) throws Exception {
		update("uwMedicalDAO.updateUwMedical", vo);
	}

	/**
	 * 건강검진을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwMedicalVO
	 * @exception Exception
	 */
	public void deleteUwMedical(UwMedicalVO vo) throws Exception {
		delete("uwMedicalDAO.deleteUwMedical", vo);
	}

	/**
	 * 건강검진을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwMedicalVO
	 * @return 조회한 건강검진
	 * @exception Exception
	 */
	public UwMedicalVO selectUwMedical(UwMedicalVO vo) throws Exception {
		return (UwMedicalVO) selectOne("uwMedicalDAO.selectUwMedical", vo);
	}

	/**
	 * 건강검진 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 건강검진 목록
	 * @exception Exception
	 */
	public List<?> selectUwMedicalList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwMedicalDAO.selectUwMedicalList", searchVO);
	}

	/**
	 * 건강검진 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 건강검진 총 갯수
	 * @exception
	 */
	public int selectUwMedicalListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwMedicalDAO.selectUwMedicalListTotCnt", searchVO);
	}

}
