package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaAssetHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaAssetHistDAO.java
 * @Description : 고정자산 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     박지영         최초생성
 * @ 2021.05.02     박지영         CSR-2021-0333 상품 개정 반영
 * @ 2022.11.23     이정민         CSR-2022-0720 상품 개정 반영
 * @ 2024.10.03     임재현         CSR-2024-0859 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faAssetHistDAO")
public class FaAssetHistDAO extends EgovAbstractMapper {

	/**
	 * 고정자산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetHistVO
	 * @exception Exception
	 */
	public void insertFaAssetHist(FaAssetHistVO vo) throws Exception {
		insert("faAssetHistDAO.insertFaAssetHist", vo);
	}

	/**
	 * 고정자산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetHistVO
	 * @exception Exception
	 */
	public void updateFaAssetHist(FaAssetHistVO vo) throws Exception {
		update("faAssetHistDAO.updateFaAssetHist", vo);
	}

	/**
	 * 고정자산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetHistVO
	 * @exception Exception
	 */
	public void deleteFaAssetHist(FaAssetHistVO vo) throws Exception {
		delete("faAssetHistDAO.deleteFaAssetHist", vo);
	}

	/**
	 * 고정자산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetHistVO
	 * @return 조회한 고정자산 변경이력
	 * @exception Exception
	 */
	public FaAssetHistVO selectFaAssetHist(FaAssetHistVO vo) throws Exception {
		return (FaAssetHistVO) selectOne("faAssetHistDAO.selectFaAssetHist", vo);
	}

	/**
	 * 고정자산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectFaAssetHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faAssetHistDAO.selectFaAssetHistList", searchVO);
	}

	/**
	 * 고정자산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 변경이력 총 갯수
	 * @exception
	 */
	public int selectFaAssetHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faAssetHistDAO.selectFaAssetHistListTotCnt", searchVO);
	}

}
