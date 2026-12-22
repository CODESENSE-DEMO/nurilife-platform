package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaAssetMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaAssetMonClsDAO.java
 * @Description : 고정자산 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     김성훈         최초생성
 * @ 2018.09.02     서준호         CSR-2018-0306 개인정보 마스킹 적용
 * @ 2020.11.26     윤태식         CSR-2020-0793 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faAssetMonClsDAO")
public class FaAssetMonClsDAO extends EgovAbstractMapper {

	/**
	 * 고정자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetMonClsVO
	 * @exception Exception
	 */
	public void insertFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		insert("faAssetMonClsDAO.insertFaAssetMonCls", vo);
	}

	/**
	 * 고정자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetMonClsVO
	 * @exception Exception
	 */
	public void updateFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		update("faAssetMonClsDAO.updateFaAssetMonCls", vo);
	}

	/**
	 * 고정자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetMonClsVO
	 * @exception Exception
	 */
	public void deleteFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		delete("faAssetMonClsDAO.deleteFaAssetMonCls", vo);
	}

	/**
	 * 고정자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetMonClsVO
	 * @return 조회한 고정자산 월마감
	 * @exception Exception
	 */
	public FaAssetMonClsVO selectFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		return (FaAssetMonClsVO) selectOne("faAssetMonClsDAO.selectFaAssetMonCls", vo);
	}

	/**
	 * 고정자산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectFaAssetMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faAssetMonClsDAO.selectFaAssetMonClsList", searchVO);
	}

	/**
	 * 고정자산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 월마감 총 갯수
	 * @exception
	 */
	public int selectFaAssetMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faAssetMonClsDAO.selectFaAssetMonClsListTotCnt", searchVO);
	}

}
