package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvFundReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvFundReconDAO.java
 * @Description : 수익증권 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     서준호         최초생성
 * @ 2013.01.20     권혁진         CSR-2013-0787 검색조건 기본값 변경
 * @ 2013.10.24     최동욱         CSR-2013-0139 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivFundReconDAO")
public class IvFundReconDAO extends EgovAbstractMapper {

	/**
	 * 수익증권 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundReconVO
	 * @exception Exception
	 */
	public void insertIvFundRecon(IvFundReconVO vo) throws Exception {
		insert("ivFundReconDAO.insertIvFundRecon", vo);
	}

	/**
	 * 수익증권 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundReconVO
	 * @exception Exception
	 */
	public void updateIvFundRecon(IvFundReconVO vo) throws Exception {
		update("ivFundReconDAO.updateIvFundRecon", vo);
	}

	/**
	 * 수익증권 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundReconVO
	 * @exception Exception
	 */
	public void deleteIvFundRecon(IvFundReconVO vo) throws Exception {
		delete("ivFundReconDAO.deleteIvFundRecon", vo);
	}

	/**
	 * 수익증권 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundReconVO
	 * @return 조회한 수익증권 대사
	 * @exception Exception
	 */
	public IvFundReconVO selectIvFundRecon(IvFundReconVO vo) throws Exception {
		return (IvFundReconVO) selectOne("ivFundReconDAO.selectIvFundRecon", vo);
	}

	/**
	 * 수익증권 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 대사 목록
	 * @exception Exception
	 */
	public List<?> selectIvFundReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivFundReconDAO.selectIvFundReconList", searchVO);
	}

	/**
	 * 수익증권 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 대사 총 갯수
	 * @exception
	 */
	public int selectIvFundReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivFundReconDAO.selectIvFundReconListTotCnt", searchVO);
	}

}
