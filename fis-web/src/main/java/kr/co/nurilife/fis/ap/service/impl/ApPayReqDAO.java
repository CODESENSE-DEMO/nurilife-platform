package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApPayReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApPayReqDAO.java
 * @Description : 지급요청에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     윤태식         최초생성
 * @ 2013.03.11     오지은         CSR-2013-0244 화면 항목 변경
 * @ 2015.01.17     조은비         CSR-2015-0739 컬럼 추가에 따른 수정
 * @ 2016.07.14     장혜린         CSR-2016-0330 검색조건 기본값 변경
 * @ 2018.11.09     임재현         CSR-2018-0621 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apPayReqDAO")
public class ApPayReqDAO extends EgovAbstractMapper {

	/**
	 * 지급요청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqVO
	 * @exception Exception
	 */
	public void insertApPayReq(ApPayReqVO vo) throws Exception {
		insert("apPayReqDAO.insertApPayReq", vo);
	}

	/**
	 * 지급요청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqVO
	 * @exception Exception
	 */
	public void updateApPayReq(ApPayReqVO vo) throws Exception {
		update("apPayReqDAO.updateApPayReq", vo);
	}

	/**
	 * 지급요청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqVO
	 * @exception Exception
	 */
	public void deleteApPayReq(ApPayReqVO vo) throws Exception {
		delete("apPayReqDAO.deleteApPayReq", vo);
	}

	/**
	 * 지급요청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqVO
	 * @return 조회한 지급요청
	 * @exception Exception
	 */
	public ApPayReqVO selectApPayReq(ApPayReqVO vo) throws Exception {
		return (ApPayReqVO) selectOne("apPayReqDAO.selectApPayReq", vo);
	}

	/**
	 * 지급요청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 목록
	 * @exception Exception
	 */
	public List<?> selectApPayReqList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apPayReqDAO.selectApPayReqList", searchVO);
	}

	/**
	 * 지급요청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 총 갯수
	 * @exception
	 */
	public int selectApPayReqListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apPayReqDAO.selectApPayReqListTotCnt", searchVO);
	}

}
