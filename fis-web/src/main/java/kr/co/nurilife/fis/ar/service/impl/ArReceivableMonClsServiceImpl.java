package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArReceivableMonClsService;
import kr.co.nurilife.fis.ar.service.ArReceivableMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArReceivableMonClsServiceImpl.java
 * @Description : 미수채권 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     황보람         최초생성
 * @ 2015.07.05     강민호         CSR-2015-0180 페이징 오류 수정
 * @ 2018.06.20     장혜린         CSR-2018-0637 운영 오류 수정
 * @ 2020.04.03     한승우         CSR-2020-0297 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arReceivableMonClsService")
public class ArReceivableMonClsServiceImpl extends EgovAbstractServiceImpl implements ArReceivableMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableMonClsServiceImpl.class);

	/** ArReceivableMonClsDAO */
	@Resource(name = "arReceivableMonClsDAO")
	private ArReceivableMonClsDAO arReceivableMonClsDAO;

	/**
	 * 미수채권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arReceivableMonClsDAO.insertArReceivableMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 미수채권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		arReceivableMonClsDAO.updateArReceivableMonCls(vo);
	}

	/**
	 * 미수채권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		arReceivableMonClsDAO.deleteArReceivableMonCls(vo);
	}

	/**
	 * 미수채권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableMonClsVO
	 * @return 조회한 미수채권 월마감
	 * @exception Exception
	 */
	@Override
	public ArReceivableMonClsVO selectArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception {
		ArReceivableMonClsVO resultVO = arReceivableMonClsDAO.selectArReceivableMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미수채권 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArReceivableMonClsList(CmmDefaultVO searchVO) throws Exception {
		return arReceivableMonClsDAO.selectArReceivableMonClsList(searchVO);
	}

	/**
	 * 미수채권 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectArReceivableMonClsListTotCnt(CmmDefaultVO searchVO) {
		return arReceivableMonClsDAO.selectArReceivableMonClsListTotCnt(searchVO);
	}

}
