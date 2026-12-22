package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbOutCallVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbOutCallDAO.java
 * @Description : 아웃바운드콜에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     김성훈         최초생성
 * @ 2016.05.11     오지은         CSR-2016-0315 성능 개선(인덱스 힌트 추가)
 * @ 2019.01.05     임재현         CSR-2019-0040 검색조건 기본값 변경
 * @ 2019.10.11     권혁진         CSR-2019-0436 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbOutCallDAO")
public class CbOutCallDAO extends EgovAbstractMapper {

	/**
	 * 아웃바운드콜을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallVO
	 * @exception Exception
	 */
	public void insertCbOutCall(CbOutCallVO vo) throws Exception {
		insert("cbOutCallDAO.insertCbOutCall", vo);
	}

	/**
	 * 아웃바운드콜을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallVO
	 * @exception Exception
	 */
	public void updateCbOutCall(CbOutCallVO vo) throws Exception {
		update("cbOutCallDAO.updateCbOutCall", vo);
	}

	/**
	 * 아웃바운드콜을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallVO
	 * @exception Exception
	 */
	public void deleteCbOutCall(CbOutCallVO vo) throws Exception {
		delete("cbOutCallDAO.deleteCbOutCall", vo);
	}

	/**
	 * 아웃바운드콜을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallVO
	 * @return 조회한 아웃바운드콜
	 * @exception Exception
	 */
	public CbOutCallVO selectCbOutCall(CbOutCallVO vo) throws Exception {
		return (CbOutCallVO) selectOne("cbOutCallDAO.selectCbOutCall", vo);
	}

	/**
	 * 아웃바운드콜 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 목록
	 * @exception Exception
	 */
	public List<?> selectCbOutCallList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbOutCallDAO.selectCbOutCallList", searchVO);
	}

	/**
	 * 아웃바운드콜 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 총 갯수
	 * @exception
	 */
	public int selectCbOutCallListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbOutCallDAO.selectCbOutCallListTotCnt", searchVO);
	}

}
