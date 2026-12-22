package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaAssetCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaAssetCrctDAO.java
 * @Description : 고정자산 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     장혜린         최초생성
 * @ 2013.01.27     임재현         CSR-2013-0501 페이징 오류 수정
 * @ 2024.07.11     임재현         CSR-2024-0661 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faAssetCrctDAO")
public class FaAssetCrctDAO extends EgovAbstractMapper {

	/**
	 * 고정자산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetCrctVO
	 * @exception Exception
	 */
	public void insertFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		insert("faAssetCrctDAO.insertFaAssetCrct", vo);
	}

	/**
	 * 고정자산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetCrctVO
	 * @exception Exception
	 */
	public void updateFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		update("faAssetCrctDAO.updateFaAssetCrct", vo);
	}

	/**
	 * 고정자산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetCrctVO
	 * @exception Exception
	 */
	public void deleteFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		delete("faAssetCrctDAO.deleteFaAssetCrct", vo);
	}

	/**
	 * 고정자산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetCrctVO
	 * @return 조회한 고정자산 정정
	 * @exception Exception
	 */
	public FaAssetCrctVO selectFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		return (FaAssetCrctVO) selectOne("faAssetCrctDAO.selectFaAssetCrct", vo);
	}

	/**
	 * 고정자산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 정정 목록
	 * @exception Exception
	 */
	public List<?> selectFaAssetCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faAssetCrctDAO.selectFaAssetCrctList", searchVO);
	}

	/**
	 * 고정자산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 정정 총 갯수
	 * @exception
	 */
	public int selectFaAssetCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faAssetCrctDAO.selectFaAssetCrctListTotCnt", searchVO);
	}

}
