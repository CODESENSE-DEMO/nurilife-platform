package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmTemplateHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmTemplateHistDAO.java
 * @Description : 메시지템플릿 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     장혜린         최초생성
 * @ 2022.04.28     오지은         CSR-2022-0023 금감원 지적사항 반영
 * @ 2022.12.27     김성훈         CSR-2022-0642 성능 개선(인덱스 힌트 추가)
 * @ 2024.07.07     윤태식         CSR-2024-0194 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smTemplateHistDAO")
public class SmTemplateHistDAO extends EgovAbstractMapper {

	/**
	 * 메시지템플릿 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateHistVO
	 * @exception Exception
	 */
	public void insertSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		insert("smTemplateHistDAO.insertSmTemplateHist", vo);
	}

	/**
	 * 메시지템플릿 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateHistVO
	 * @exception Exception
	 */
	public void updateSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		update("smTemplateHistDAO.updateSmTemplateHist", vo);
	}

	/**
	 * 메시지템플릿 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateHistVO
	 * @exception Exception
	 */
	public void deleteSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		delete("smTemplateHistDAO.deleteSmTemplateHist", vo);
	}

	/**
	 * 메시지템플릿 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateHistVO
	 * @return 조회한 메시지템플릿 변경이력
	 * @exception Exception
	 */
	public SmTemplateHistVO selectSmTemplateHist(SmTemplateHistVO vo) throws Exception {
		return (SmTemplateHistVO) selectOne("smTemplateHistDAO.selectSmTemplateHist", vo);
	}

	/**
	 * 메시지템플릿 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectSmTemplateHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smTemplateHistDAO.selectSmTemplateHistList", searchVO);
	}

	/**
	 * 메시지템플릿 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 변경이력 총 갯수
	 * @exception
	 */
	public int selectSmTemplateHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smTemplateHistDAO.selectSmTemplateHistListTotCnt", searchVO);
	}

}
