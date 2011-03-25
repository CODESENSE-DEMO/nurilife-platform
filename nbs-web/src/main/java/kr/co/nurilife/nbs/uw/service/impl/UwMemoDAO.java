package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwMemoVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwMemoDAO.java
 * @Description : 심사메모에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     오지은         최초생성
 * @ 2016.07.07     신미경         CSR-2016-0799 금감원 지적사항 반영
 * @ 2017.08.19     김성훈         CSR-2017-0367 신규 상품 대응
 * @ 2017.11.22     신미경         CSR-2017-0235 컬럼 추가에 따른 수정
 * @ 2021.05.18     최동욱         CSR-2021-0580 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwMemoDAO")
public class UwMemoDAO extends EgovAbstractMapper {

	/**
	 * 심사메모을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwMemoVO
	 * @exception Exception
	 */
	public void insertUwMemo(UwMemoVO vo) throws Exception {
		insert("uwMemoDAO.insertUwMemo", vo);
	}

	/**
	 * 심사메모을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwMemoVO
	 * @exception Exception
	 */
	public void updateUwMemo(UwMemoVO vo) throws Exception {
		update("uwMemoDAO.updateUwMemo", vo);
	}

	/**
	 * 심사메모을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwMemoVO
	 * @exception Exception
	 */
	public void deleteUwMemo(UwMemoVO vo) throws Exception {
		delete("uwMemoDAO.deleteUwMemo", vo);
	}

	/**
	 * 심사메모을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwMemoVO
	 * @return 조회한 심사메모
	 * @exception Exception
	 */
	public UwMemoVO selectUwMemo(UwMemoVO vo) throws Exception {
		return (UwMemoVO) selectOne("uwMemoDAO.selectUwMemo", vo);
	}

	/**
	 * 심사메모 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사메모 목록
	 * @exception Exception
	 */
	public List<?> selectUwMemoList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwMemoDAO.selectUwMemoList", searchVO);
	}

	/**
	 * 심사메모 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사메모 총 갯수
	 * @exception
	 */
	public int selectUwMemoListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwMemoDAO.selectUwMemoListTotCnt", searchVO);
	}

}
