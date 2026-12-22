package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsReserveMonClsService;
import kr.co.nurilife.fis.rs.service.RsReserveMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsReserveMonClsServiceImpl.java
 * @Description : 책임준비금 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     황보람         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsReserveMonClsService")
public class RsReserveMonClsServiceImpl extends EgovAbstractServiceImpl implements RsReserveMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveMonClsServiceImpl.class);

	/** RsReserveMonClsDAO */
	@Resource(name = "rsReserveMonClsDAO")
	private RsReserveMonClsDAO rsReserveMonClsDAO;

	/**
	 * 책임준비금 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsReserveMonClsDAO.insertRsReserveMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 책임준비금 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		rsReserveMonClsDAO.updateRsReserveMonCls(vo);
	}

	/**
	 * 책임준비금 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		rsReserveMonClsDAO.deleteRsReserveMonCls(vo);
	}

	/**
	 * 책임준비금 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveMonClsVO
	 * @return 조회한 책임준비금 월마감
	 * @exception Exception
	 */
	@Override
	public RsReserveMonClsVO selectRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		RsReserveMonClsVO resultVO = rsReserveMonClsDAO.selectRsReserveMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 책임준비금 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsReserveMonClsList(CmmDefaultVO searchVO) throws Exception {
		return rsReserveMonClsDAO.selectRsReserveMonClsList(searchVO);
	}

	/**
	 * 책임준비금 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsReserveMonClsListTotCnt(CmmDefaultVO searchVO) {
		return rsReserveMonClsDAO.selectRsReserveMonClsListTotCnt(searchVO);
	}

}
