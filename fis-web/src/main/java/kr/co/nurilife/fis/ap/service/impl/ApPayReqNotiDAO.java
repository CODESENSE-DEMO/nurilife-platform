package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApPayReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApPayReqNotiDAO.java
 * @Description : 지급요청 통지에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     최동욱         최초생성
 * @ 2016.02.16     서준호         CSR-2016-0628 권한 체크 추가
 * @ 2024.08.05     신미경         CSR-2024-0686 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apPayReqNotiDAO")
public class ApPayReqNotiDAO extends EgovAbstractMapper {

	/**
	 * 지급요청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqNotiVO
	 * @exception Exception
	 */
	public void insertApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		insert("apPayReqNotiDAO.insertApPayReqNoti", vo);
	}

	/**
	 * 지급요청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqNotiVO
	 * @exception Exception
	 */
	public void updateApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		update("apPayReqNotiDAO.updateApPayReqNoti", vo);
	}

	/**
	 * 지급요청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqNotiVO
	 * @exception Exception
	 */
	public void deleteApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		delete("apPayReqNotiDAO.deleteApPayReqNoti", vo);
	}

	/**
	 * 지급요청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqNotiVO
	 * @return 조회한 지급요청 통지
	 * @exception Exception
	 */
	public ApPayReqNotiVO selectApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		return (ApPayReqNotiVO) selectOne("apPayReqNotiDAO.selectApPayReqNoti", vo);
	}

	/**
	 * 지급요청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 통지 목록
	 * @exception Exception
	 */
	public List<?> selectApPayReqNotiList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apPayReqNotiDAO.selectApPayReqNotiList", searchVO);
	}

	/**
	 * 지급요청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 통지 총 갯수
	 * @exception
	 */
	public int selectApPayReqNotiListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apPayReqNotiDAO.selectApPayReqNotiListTotCnt", searchVO);
	}

}
