package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsIbnrReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsIbnrReconDAO.java
 * @Description : 미보고발생손해액 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     신미경         최초생성
 * @ 2013.05.05     황보람         CSR-2013-0447 컬럼 추가에 따른 수정
 * @ 2013.11.02     한승우         CSR-2013-0883 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsIbnrReconDAO")
public class RsIbnrReconDAO extends EgovAbstractMapper {

	/**
	 * 미보고발생손해액 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrReconVO
	 * @exception Exception
	 */
	public void insertRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		insert("rsIbnrReconDAO.insertRsIbnrRecon", vo);
	}

	/**
	 * 미보고발생손해액 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrReconVO
	 * @exception Exception
	 */
	public void updateRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		update("rsIbnrReconDAO.updateRsIbnrRecon", vo);
	}

	/**
	 * 미보고발생손해액 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrReconVO
	 * @exception Exception
	 */
	public void deleteRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		delete("rsIbnrReconDAO.deleteRsIbnrRecon", vo);
	}

	/**
	 * 미보고발생손해액 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrReconVO
	 * @return 조회한 미보고발생손해액 대사
	 * @exception Exception
	 */
	public RsIbnrReconVO selectRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		return (RsIbnrReconVO) selectOne("rsIbnrReconDAO.selectRsIbnrRecon", vo);
	}

	/**
	 * 미보고발생손해액 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 대사 목록
	 * @exception Exception
	 */
	public List<?> selectRsIbnrReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsIbnrReconDAO.selectRsIbnrReconList", searchVO);
	}

	/**
	 * 미보고발생손해액 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 대사 총 갯수
	 * @exception
	 */
	public int selectRsIbnrReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsIbnrReconDAO.selectRsIbnrReconListTotCnt", searchVO);
	}

}
