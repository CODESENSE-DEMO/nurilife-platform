package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvBondHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvBondHistDAO.java
 * @Description : 채권투자 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     한승우         최초생성
 * @ 2013.06.02     최동욱         CSR-2013-0563 컬럼 추가에 따른 수정
 * @ 2013.11.20     이정민         CSR-2013-0416 권한 체크 추가
 * @ 2017.04.04     황보람         CSR-2017-0479 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivBondHistDAO")
public class IvBondHistDAO extends EgovAbstractMapper {

	/**
	 * 채권투자 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondHistVO
	 * @exception Exception
	 */
	public void insertIvBondHist(IvBondHistVO vo) throws Exception {
		insert("ivBondHistDAO.insertIvBondHist", vo);
	}

	/**
	 * 채권투자 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondHistVO
	 * @exception Exception
	 */
	public void updateIvBondHist(IvBondHistVO vo) throws Exception {
		update("ivBondHistDAO.updateIvBondHist", vo);
	}

	/**
	 * 채권투자 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondHistVO
	 * @exception Exception
	 */
	public void deleteIvBondHist(IvBondHistVO vo) throws Exception {
		delete("ivBondHistDAO.deleteIvBondHist", vo);
	}

	/**
	 * 채권투자 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondHistVO
	 * @return 조회한 채권투자 변경이력
	 * @exception Exception
	 */
	public IvBondHistVO selectIvBondHist(IvBondHistVO vo) throws Exception {
		return (IvBondHistVO) selectOne("ivBondHistDAO.selectIvBondHist", vo);
	}

	/**
	 * 채권투자 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectIvBondHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivBondHistDAO.selectIvBondHistList", searchVO);
	}

	/**
	 * 채권투자 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 변경이력 총 갯수
	 * @exception
	 */
	public int selectIvBondHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivBondHistDAO.selectIvBondHistListTotCnt", searchVO);
	}

}
