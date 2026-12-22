package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsIbnrAprvService;
import kr.co.nurilife.fis.rs.service.RsIbnrAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsIbnrAprvServiceImpl.java
 * @Description : 미보고발생손해액 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     황보람         최초생성
 * @ 2023.01.07     이정민         CSR-2023-0771 정렬순서 변경
 * @ 2024.01.21     장혜린         CSR-2024-0536 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsIbnrAprvService")
public class RsIbnrAprvServiceImpl extends EgovAbstractServiceImpl implements RsIbnrAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrAprvServiceImpl.class);

	/** RsIbnrAprvDAO */
	@Resource(name = "rsIbnrAprvDAO")
	private RsIbnrAprvDAO rsIbnrAprvDAO;

	/**
	 * 미보고발생손해액 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsIbnrAprvDAO.insertRsIbnrAprv(vo);
		return vo.getIbnrNo();
	}

	/**
	 * 미보고발생손해액 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		rsIbnrAprvDAO.updateRsIbnrAprv(vo);
	}

	/**
	 * 미보고발생손해액 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		rsIbnrAprvDAO.deleteRsIbnrAprv(vo);
	}

	/**
	 * 미보고발생손해액 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrAprvVO
	 * @return 조회한 미보고발생손해액 결재
	 * @exception Exception
	 */
	@Override
	public RsIbnrAprvVO selectRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		RsIbnrAprvVO resultVO = rsIbnrAprvDAO.selectRsIbnrAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미보고발생손해액 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsIbnrAprvList(CmmDefaultVO searchVO) throws Exception {
		return rsIbnrAprvDAO.selectRsIbnrAprvList(searchVO);
	}

	/**
	 * 미보고발생손해액 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsIbnrAprvListTotCnt(CmmDefaultVO searchVO) {
		return rsIbnrAprvDAO.selectRsIbnrAprvListTotCnt(searchVO);
	}

}
