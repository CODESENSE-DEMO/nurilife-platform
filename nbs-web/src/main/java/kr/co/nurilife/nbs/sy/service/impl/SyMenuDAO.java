package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.sy.service.SyMenuVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SyMenuDAO.java
 * @Description : 메뉴에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.04     신미경         최초생성
 * @ 2019.05.12     신미경         CSR-2019-0836 예외처리 보완
 * @ 2020.06.07     조은비         CSR-2020-0351 상품 개정 반영
 * @ 2021.03.02     정수진         CSR-2021-0345 차세대 전환 대응
 * @ 2022.09.10     최동욱         CSR-2022-0885 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("syMenuDAO")
public class SyMenuDAO extends EgovAbstractMapper {

	/**
	 * 메뉴을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyMenuVO
	 * @exception Exception
	 */
	public void insertSyMenu(SyMenuVO vo) throws Exception {
		insert("syMenuDAO.insertSyMenu", vo);
	}

	/**
	 * 메뉴을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyMenuVO
	 * @exception Exception
	 */
	public void updateSyMenu(SyMenuVO vo) throws Exception {
		update("syMenuDAO.updateSyMenu", vo);
	}

	/**
	 * 메뉴을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyMenuVO
	 * @exception Exception
	 */
	public void deleteSyMenu(SyMenuVO vo) throws Exception {
		delete("syMenuDAO.deleteSyMenu", vo);
	}

	/**
	 * 메뉴을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyMenuVO
	 * @return 조회한 메뉴
	 * @exception Exception
	 */
	public SyMenuVO selectSyMenu(SyMenuVO vo) throws Exception {
		return (SyMenuVO) selectOne("syMenuDAO.selectSyMenu", vo);
	}

	/**
	 * 메뉴 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메뉴 목록
	 * @exception Exception
	 */
	public List<?> selectSyMenuList(CmmDefaultVO searchVO) throws Exception {
		return selectList("syMenuDAO.selectSyMenuList", searchVO);
	}

	/**
	 * 메뉴 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메뉴 총 갯수
	 * @exception
	 */
	public int selectSyMenuListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("syMenuDAO.selectSyMenuListTotCnt", searchVO);
	}

}
