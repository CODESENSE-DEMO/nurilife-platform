package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvBondMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvBondMonClsDAO.java
 * @Description : 채권투자 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     정수진         최초생성
 * @ 2021.12.16     한승우         CSR-2021-0270 예외처리 보완
 * @ 2024.04.23     권혁진         CSR-2024-0456 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivBondMonClsDAO")
public class IvBondMonClsDAO extends EgovAbstractMapper {

	/**
	 * 채권투자 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondMonClsVO
	 * @exception Exception
	 */
	public void insertIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		insert("ivBondMonClsDAO.insertIvBondMonCls", vo);
	}

	/**
	 * 채권투자 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondMonClsVO
	 * @exception Exception
	 */
	public void updateIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		update("ivBondMonClsDAO.updateIvBondMonCls", vo);
	}

	/**
	 * 채권투자 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondMonClsVO
	 * @exception Exception
	 */
	public void deleteIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		delete("ivBondMonClsDAO.deleteIvBondMonCls", vo);
	}

	/**
	 * 채권투자 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondMonClsVO
	 * @return 조회한 채권투자 월마감
	 * @exception Exception
	 */
	public IvBondMonClsVO selectIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		return (IvBondMonClsVO) selectOne("ivBondMonClsDAO.selectIvBondMonCls", vo);
	}

	/**
	 * 채권투자 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectIvBondMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivBondMonClsDAO.selectIvBondMonClsList", searchVO);
	}

	/**
	 * 채권투자 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 월마감 총 갯수
	 * @exception
	 */
	public int selectIvBondMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivBondMonClsDAO.selectIvBondMonClsListTotCnt", searchVO);
	}

}
