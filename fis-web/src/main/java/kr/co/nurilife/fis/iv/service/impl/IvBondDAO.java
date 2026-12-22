package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvBondVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvBondDAO.java
 * @Description : 채권투자에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     황보람         최초생성
 * @ 2016.01.25     임재현         CSR-2016-0238 상품 개정 반영
 * @ 2022.04.22     조은비         CSR-2022-0612 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivBondDAO")
public class IvBondDAO extends EgovAbstractMapper {

	/**
	 * 채권투자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondVO
	 * @exception Exception
	 */
	public void insertIvBond(IvBondVO vo) throws Exception {
		insert("ivBondDAO.insertIvBond", vo);
	}

	/**
	 * 채권투자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondVO
	 * @exception Exception
	 */
	public void updateIvBond(IvBondVO vo) throws Exception {
		update("ivBondDAO.updateIvBond", vo);
	}

	/**
	 * 채권투자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondVO
	 * @exception Exception
	 */
	public void deleteIvBond(IvBondVO vo) throws Exception {
		delete("ivBondDAO.deleteIvBond", vo);
	}

	/**
	 * 채권투자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondVO
	 * @return 조회한 채권투자
	 * @exception Exception
	 */
	public IvBondVO selectIvBond(IvBondVO vo) throws Exception {
		return (IvBondVO) selectOne("ivBondDAO.selectIvBond", vo);
	}

	/**
	 * 채권투자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 목록
	 * @exception Exception
	 */
	public List<?> selectIvBondList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivBondDAO.selectIvBondList", searchVO);
	}

	/**
	 * 채권투자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 총 갯수
	 * @exception
	 */
	public int selectIvBondListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivBondDAO.selectIvBondListTotCnt", searchVO);
	}

}
