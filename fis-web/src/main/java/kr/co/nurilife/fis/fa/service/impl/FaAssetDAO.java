package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaAssetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaAssetDAO.java
 * @Description : 고정자산에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faAssetDAO")
public class FaAssetDAO extends EgovAbstractMapper {

	/**
	 * 고정자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetVO
	 * @exception Exception
	 */
	public void insertFaAsset(FaAssetVO vo) throws Exception {
		insert("faAssetDAO.insertFaAsset", vo);
	}

	/**
	 * 고정자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetVO
	 * @exception Exception
	 */
	public void updateFaAsset(FaAssetVO vo) throws Exception {
		update("faAssetDAO.updateFaAsset", vo);
	}

	/**
	 * 고정자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetVO
	 * @exception Exception
	 */
	public void deleteFaAsset(FaAssetVO vo) throws Exception {
		delete("faAssetDAO.deleteFaAsset", vo);
	}

	/**
	 * 고정자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetVO
	 * @return 조회한 고정자산
	 * @exception Exception
	 */
	public FaAssetVO selectFaAsset(FaAssetVO vo) throws Exception {
		return (FaAssetVO) selectOne("faAssetDAO.selectFaAsset", vo);
	}

	/**
	 * 고정자산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 목록
	 * @exception Exception
	 */
	public List<?> selectFaAssetList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faAssetDAO.selectFaAssetList", searchVO);
	}

	/**
	 * 고정자산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 총 갯수
	 * @exception
	 */
	public int selectFaAssetListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faAssetDAO.selectFaAssetListTotCnt", searchVO);
	}

}
