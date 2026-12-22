package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvFundMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvFundMonClsDAO.java
 * @Description : 수익증권 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     이정민         최초생성
 * @ 2015.12.24     서준호         CSR-2015-0506 개인정보 마스킹 적용
 * @ 2019.10.10     강민호         CSR-2019-0638 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivFundMonClsDAO")
public class IvFundMonClsDAO extends EgovAbstractMapper {

	/**
	 * 수익증권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundMonClsVO
	 * @exception Exception
	 */
	public void insertIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		insert("ivFundMonClsDAO.insertIvFundMonCls", vo);
	}

	/**
	 * 수익증권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundMonClsVO
	 * @exception Exception
	 */
	public void updateIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		update("ivFundMonClsDAO.updateIvFundMonCls", vo);
	}

	/**
	 * 수익증권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundMonClsVO
	 * @exception Exception
	 */
	public void deleteIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		delete("ivFundMonClsDAO.deleteIvFundMonCls", vo);
	}

	/**
	 * 수익증권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundMonClsVO
	 * @return 조회한 수익증권 월마감
	 * @exception Exception
	 */
	public IvFundMonClsVO selectIvFundMonCls(IvFundMonClsVO vo) throws Exception {
		return (IvFundMonClsVO) selectOne("ivFundMonClsDAO.selectIvFundMonCls", vo);
	}

	/**
	 * 수익증권 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectIvFundMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivFundMonClsDAO.selectIvFundMonClsList", searchVO);
	}

	/**
	 * 수익증권 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 월마감 총 갯수
	 * @exception
	 */
	public int selectIvFundMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivFundMonClsDAO.selectIvFundMonClsListTotCnt", searchVO);
	}

}
