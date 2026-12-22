package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmTemplateAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmTemplateAprvDAO.java
 * @Description : 메시지템플릿 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     김성훈         최초생성
 * @ 2014.10.15     김성훈         CSR-2014-0500 운영 오류 수정
 * @ 2018.08.04     한승우         CSR-2018-0572 검색조건 기본값 변경
 * @ 2019.10.22     장혜린         CSR-2019-0438 조회조건 추가
 * @ 2020.05.25     오지은         CSR-2020-0233 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smTemplateAprvDAO")
public class SmTemplateAprvDAO extends EgovAbstractMapper {

	/**
	 * 메시지템플릿 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateAprvVO
	 * @exception Exception
	 */
	public void insertSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		insert("smTemplateAprvDAO.insertSmTemplateAprv", vo);
	}

	/**
	 * 메시지템플릿 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateAprvVO
	 * @exception Exception
	 */
	public void updateSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		update("smTemplateAprvDAO.updateSmTemplateAprv", vo);
	}

	/**
	 * 메시지템플릿 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateAprvVO
	 * @exception Exception
	 */
	public void deleteSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		delete("smTemplateAprvDAO.deleteSmTemplateAprv", vo);
	}

	/**
	 * 메시지템플릿 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAprvVO
	 * @return 조회한 메시지템플릿 결재
	 * @exception Exception
	 */
	public SmTemplateAprvVO selectSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		return (SmTemplateAprvVO) selectOne("smTemplateAprvDAO.selectSmTemplateAprv", vo);
	}

	/**
	 * 메시지템플릿 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 결재 목록
	 * @exception Exception
	 */
	public List<?> selectSmTemplateAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smTemplateAprvDAO.selectSmTemplateAprvList", searchVO);
	}

	/**
	 * 메시지템플릿 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 결재 총 갯수
	 * @exception
	 */
	public int selectSmTemplateAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smTemplateAprvDAO.selectSmTemplateAprvListTotCnt", searchVO);
	}

}
