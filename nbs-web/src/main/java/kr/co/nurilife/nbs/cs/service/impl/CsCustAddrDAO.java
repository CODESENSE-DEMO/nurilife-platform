package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cs.service.CsCustAddrVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CsCustAddrDAO.java
 * @Description : 고객주소에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     오지은         최초생성
 * @ 2017.11.14     한승우         CSR-2017-0142 불필요 로그 정리
 * @ 2017.11.24     이정민         CSR-2017-0433 정렬순서 변경
 * @ 2019.09.28     이정민         CSR-2019-0593 컬럼 추가에 따른 수정
 * @ 2020.06.15     이정민         CSR-2020-0525 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("csCustAddrDAO")
public class CsCustAddrDAO extends EgovAbstractMapper {

	/**
	 * 고객주소을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustAddrVO
	 * @exception Exception
	 */
	public void insertCsCustAddr(CsCustAddrVO vo) throws Exception {
		insert("csCustAddrDAO.insertCsCustAddr", vo);
	}

	/**
	 * 고객주소을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustAddrVO
	 * @exception Exception
	 */
	public void updateCsCustAddr(CsCustAddrVO vo) throws Exception {
		update("csCustAddrDAO.updateCsCustAddr", vo);
	}

	/**
	 * 고객주소을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustAddrVO
	 * @exception Exception
	 */
	public void deleteCsCustAddr(CsCustAddrVO vo) throws Exception {
		delete("csCustAddrDAO.deleteCsCustAddr", vo);
	}

	/**
	 * 고객주소을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAddrVO
	 * @return 조회한 고객주소
	 * @exception Exception
	 */
	public CsCustAddrVO selectCsCustAddr(CsCustAddrVO vo) throws Exception {
		return (CsCustAddrVO) selectOne("csCustAddrDAO.selectCsCustAddr", vo);
	}

	/**
	 * 고객주소 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객주소 목록
	 * @exception Exception
	 */
	public List<?> selectCsCustAddrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("csCustAddrDAO.selectCsCustAddrList", searchVO);
	}

	/**
	 * 고객주소 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객주소 총 갯수
	 * @exception
	 */
	public int selectCsCustAddrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("csCustAddrDAO.selectCsCustAddrListTotCnt", searchVO);
	}

}
