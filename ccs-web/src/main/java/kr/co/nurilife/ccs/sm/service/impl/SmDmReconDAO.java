package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmDmReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmDmReconDAO.java
 * @Description : 우편발송 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     임재현         최초생성
 * @ 2014.12.06     조은비         CSR-2014-0520 컬럼 추가에 따른 수정
 * @ 2021.07.17     장혜린         CSR-2021-0839 예외처리 보완
 * @ 2022.03.06     황보람         CSR-2022-0566 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smDmReconDAO")
public class SmDmReconDAO extends EgovAbstractMapper {

	/**
	 * 우편발송 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmReconVO
	 * @exception Exception
	 */
	public void insertSmDmRecon(SmDmReconVO vo) throws Exception {
		insert("smDmReconDAO.insertSmDmRecon", vo);
	}

	/**
	 * 우편발송 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmReconVO
	 * @exception Exception
	 */
	public void updateSmDmRecon(SmDmReconVO vo) throws Exception {
		update("smDmReconDAO.updateSmDmRecon", vo);
	}

	/**
	 * 우편발송 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmReconVO
	 * @exception Exception
	 */
	public void deleteSmDmRecon(SmDmReconVO vo) throws Exception {
		delete("smDmReconDAO.deleteSmDmRecon", vo);
	}

	/**
	 * 우편발송 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmReconVO
	 * @return 조회한 우편발송 대사
	 * @exception Exception
	 */
	public SmDmReconVO selectSmDmRecon(SmDmReconVO vo) throws Exception {
		return (SmDmReconVO) selectOne("smDmReconDAO.selectSmDmRecon", vo);
	}

	/**
	 * 우편발송 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 대사 목록
	 * @exception Exception
	 */
	public List<?> selectSmDmReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smDmReconDAO.selectSmDmReconList", searchVO);
	}

	/**
	 * 우편발송 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 대사 총 갯수
	 * @exception
	 */
	public int selectSmDmReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smDmReconDAO.selectSmDmReconListTotCnt", searchVO);
	}

}
