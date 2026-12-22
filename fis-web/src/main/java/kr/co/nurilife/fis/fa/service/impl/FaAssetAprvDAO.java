package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaAssetAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaAssetAprvDAO.java
 * @Description : 고정자산 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     최동욱         최초생성
 * @ 2020.03.26     권혁진         CSR-2020-0370 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faAssetAprvDAO")
public class FaAssetAprvDAO extends EgovAbstractMapper {

	/**
	 * 고정자산 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetAprvVO
	 * @exception Exception
	 */
	public void insertFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		insert("faAssetAprvDAO.insertFaAssetAprv", vo);
	}

	/**
	 * 고정자산 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetAprvVO
	 * @exception Exception
	 */
	public void updateFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		update("faAssetAprvDAO.updateFaAssetAprv", vo);
	}

	/**
	 * 고정자산 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetAprvVO
	 * @exception Exception
	 */
	public void deleteFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		delete("faAssetAprvDAO.deleteFaAssetAprv", vo);
	}

	/**
	 * 고정자산 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetAprvVO
	 * @return 조회한 고정자산 결재
	 * @exception Exception
	 */
	public FaAssetAprvVO selectFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		return (FaAssetAprvVO) selectOne("faAssetAprvDAO.selectFaAssetAprv", vo);
	}

	/**
	 * 고정자산 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 결재 목록
	 * @exception Exception
	 */
	public List<?> selectFaAssetAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faAssetAprvDAO.selectFaAssetAprvList", searchVO);
	}

	/**
	 * 고정자산 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 결재 총 갯수
	 * @exception
	 */
	public int selectFaAssetAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faAssetAprvDAO.selectFaAssetAprvListTotCnt", searchVO);
	}

}
