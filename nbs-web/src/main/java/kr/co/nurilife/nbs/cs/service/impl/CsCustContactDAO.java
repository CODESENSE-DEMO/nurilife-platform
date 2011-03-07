package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cs.service.CsCustContactVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CsCustContactDAO.java
 * @Description : 고객접촉이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     김성훈         최초생성
 * @ 2017.11.11     정수진         CSR-2017-0616 성능 개선(인덱스 힌트 추가)
 * @ 2021.06.07     황보람         CSR-2021-0560 운영 오류 수정
 * @ 2023.10.09     정수진         CSR-2023-0892 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("csCustContactDAO")
public class CsCustContactDAO extends EgovAbstractMapper {

	/**
	 * 고객접촉이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustContactVO
	 * @exception Exception
	 */
	public void insertCsCustContact(CsCustContactVO vo) throws Exception {
		insert("csCustContactDAO.insertCsCustContact", vo);
	}

	/**
	 * 고객접촉이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustContactVO
	 * @exception Exception
	 */
	public void updateCsCustContact(CsCustContactVO vo) throws Exception {
		update("csCustContactDAO.updateCsCustContact", vo);
	}

	/**
	 * 고객접촉이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustContactVO
	 * @exception Exception
	 */
	public void deleteCsCustContact(CsCustContactVO vo) throws Exception {
		delete("csCustContactDAO.deleteCsCustContact", vo);
	}

	/**
	 * 고객접촉이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustContactVO
	 * @return 조회한 고객접촉이력
	 * @exception Exception
	 */
	public CsCustContactVO selectCsCustContact(CsCustContactVO vo) throws Exception {
		return (CsCustContactVO) selectOne("csCustContactDAO.selectCsCustContact", vo);
	}

	/**
	 * 고객접촉이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객접촉이력 목록
	 * @exception Exception
	 */
	public List<?> selectCsCustContactList(CmmDefaultVO searchVO) throws Exception {
		return selectList("csCustContactDAO.selectCsCustContactList", searchVO);
	}

	/**
	 * 고객접촉이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객접촉이력 총 갯수
	 * @exception
	 */
	public int selectCsCustContactListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("csCustContactDAO.selectCsCustContactListTotCnt", searchVO);
	}

}
