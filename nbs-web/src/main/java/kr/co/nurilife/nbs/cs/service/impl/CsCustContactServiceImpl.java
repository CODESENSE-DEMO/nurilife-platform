package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cs.service.CsCustContactService;
import kr.co.nurilife.nbs.cs.service.CsCustContactVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CsCustContactServiceImpl.java
 * @Description : 고객접촉이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     강민호         최초생성
 * @ 2012.05.01     권혁진         CSR-2012-0810 페이징 오류 수정
 * @ 2018.12.25     강민호         CSR-2018-0264 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("csCustContactService")
public class CsCustContactServiceImpl extends EgovAbstractServiceImpl implements CsCustContactService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustContactServiceImpl.class);

	/** CsCustContactDAO */
	@Resource(name = "csCustContactDAO")
	private CsCustContactDAO csCustContactDAO;

	/**
	 * 고객접촉이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustContactVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCsCustContact(CsCustContactVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		csCustContactDAO.insertCsCustContact(vo);
		return vo.getCustNo();
	}

	/**
	 * 고객접촉이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustContactVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCsCustContact(CsCustContactVO vo) throws Exception {
		csCustContactDAO.updateCsCustContact(vo);
	}

	/**
	 * 고객접촉이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustContactVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCsCustContact(CsCustContactVO vo) throws Exception {
		csCustContactDAO.deleteCsCustContact(vo);
	}

	/**
	 * 고객접촉이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustContactVO
	 * @return 조회한 고객접촉이력
	 * @exception Exception
	 */
	@Override
	public CsCustContactVO selectCsCustContact(CsCustContactVO vo) throws Exception {
		CsCustContactVO resultVO = csCustContactDAO.selectCsCustContact(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객접촉이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객접촉이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCsCustContactList(CmmDefaultVO searchVO) throws Exception {
		return csCustContactDAO.selectCsCustContactList(searchVO);
	}

	/**
	 * 고객접촉이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객접촉이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCsCustContactListTotCnt(CmmDefaultVO searchVO) {
		return csCustContactDAO.selectCsCustContactListTotCnt(searchVO);
	}

}
