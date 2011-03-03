package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmCodeDetailVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CmmCodeDetailDAO.java
 * @Description : 공통상세코드에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.12     정수진         최초생성
 * @ 2018.12.23     장혜린         CSR-2018-0405 페이징 오류 수정
 * @ 2021.09.17     윤태식         CSR-2021-0509 불필요 로그 정리
 * @ 2023.02.18     최동욱         CSR-2023-0610 화면 항목 변경
 * @ 2023.04.26     오지은         CSR-2023-0473 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cmmCodeDetailDAO")
public class CmmCodeDetailDAO extends EgovAbstractMapper {

	/**
	 * 공통상세코드을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmCodeDetailVO
	 * @exception Exception
	 */
	public void insertCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		insert("cmmCodeDetailDAO.insertCmmCodeDetail", vo);
	}

	/**
	 * 공통상세코드을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmCodeDetailVO
	 * @exception Exception
	 */
	public void updateCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		update("cmmCodeDetailDAO.updateCmmCodeDetail", vo);
	}

	/**
	 * 공통상세코드을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmCodeDetailVO
	 * @exception Exception
	 */
	public void deleteCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		delete("cmmCodeDetailDAO.deleteCmmCodeDetail", vo);
	}

	/**
	 * 공통상세코드을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmCodeDetailVO
	 * @return 조회한 공통상세코드
	 * @exception Exception
	 */
	public CmmCodeDetailVO selectCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		return (CmmCodeDetailVO) selectOne("cmmCodeDetailDAO.selectCmmCodeDetail", vo);
	}

	/**
	 * 공통상세코드 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통상세코드 목록
	 * @exception Exception
	 */
	public List<?> selectCmmCodeDetailList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cmmCodeDetailDAO.selectCmmCodeDetailList", searchVO);
	}

	/**
	 * 공통상세코드 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통상세코드 총 갯수
	 * @exception
	 */
	public int selectCmmCodeDetailListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cmmCodeDetailDAO.selectCmmCodeDetailListTotCnt", searchVO);
	}

}
