package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.sy.service.SyMenuService;
import kr.co.nurilife.nbs.sy.service.SyMenuVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SyMenuServiceImpl.java
 * @Description : 메뉴 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.04     정수진         최초생성
 * @ 2014.06.05     김성훈         CSR-2014-0134 컬럼 추가에 따른 수정
 * @ 2014.09.26     최동욱         CSR-2014-0100 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("syMenuService")
public class SyMenuServiceImpl extends EgovAbstractServiceImpl implements SyMenuService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyMenuServiceImpl.class);

	/** SyMenuDAO */
	@Resource(name = "syMenuDAO")
	private SyMenuDAO syMenuDAO;

	/**
	 * 메뉴을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyMenuVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSyMenu(SyMenuVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		syMenuDAO.insertSyMenu(vo);
		return vo.getMenuNo();
	}

	/**
	 * 메뉴을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyMenuVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSyMenu(SyMenuVO vo) throws Exception {
		syMenuDAO.updateSyMenu(vo);
	}

	/**
	 * 메뉴을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyMenuVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSyMenu(SyMenuVO vo) throws Exception {
		syMenuDAO.deleteSyMenu(vo);
	}

	/**
	 * 메뉴을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyMenuVO
	 * @return 조회한 메뉴
	 * @exception Exception
	 */
	@Override
	public SyMenuVO selectSyMenu(SyMenuVO vo) throws Exception {
		SyMenuVO resultVO = syMenuDAO.selectSyMenu(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 메뉴 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메뉴 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSyMenuList(CmmDefaultVO searchVO) throws Exception {
		return syMenuDAO.selectSyMenuList(searchVO);
	}

	/**
	 * 메뉴 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메뉴 총 갯수
	 * @exception
	 */
	@Override
	public int selectSyMenuListTotCnt(CmmDefaultVO searchVO) {
		return syMenuDAO.selectSyMenuListTotCnt(searchVO);
	}

}
