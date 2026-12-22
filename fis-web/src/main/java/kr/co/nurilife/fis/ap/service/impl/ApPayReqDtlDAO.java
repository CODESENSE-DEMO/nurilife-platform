package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApPayReqDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApPayReqDtlDAO.java
 * @Description : 지급요청 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     권혁진         최초생성
 * @ 2024.05.18     정수진         CSR-2024-0038 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apPayReqDtlDAO")
public class ApPayReqDtlDAO extends EgovAbstractMapper {

	/**
	 * 지급요청 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqDtlVO
	 * @exception Exception
	 */
	public void insertApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		insert("apPayReqDtlDAO.insertApPayReqDtl", vo);
	}

	/**
	 * 지급요청 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqDtlVO
	 * @exception Exception
	 */
	public void updateApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		update("apPayReqDtlDAO.updateApPayReqDtl", vo);
	}

	/**
	 * 지급요청 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqDtlVO
	 * @exception Exception
	 */
	public void deleteApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		delete("apPayReqDtlDAO.deleteApPayReqDtl", vo);
	}

	/**
	 * 지급요청 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqDtlVO
	 * @return 조회한 지급요청 상세
	 * @exception Exception
	 */
	public ApPayReqDtlVO selectApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		return (ApPayReqDtlVO) selectOne("apPayReqDtlDAO.selectApPayReqDtl", vo);
	}

	/**
	 * 지급요청 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 상세 목록
	 * @exception Exception
	 */
	public List<?> selectApPayReqDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apPayReqDtlDAO.selectApPayReqDtlList", searchVO);
	}

	/**
	 * 지급요청 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 상세 총 갯수
	 * @exception
	 */
	public int selectApPayReqDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apPayReqDtlDAO.selectApPayReqDtlListTotCnt", searchVO);
	}

}
