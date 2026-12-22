package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmDismissAprvService;
import kr.co.nurilife.sfa.rm.service.RmDismissAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmDismissAprvServiceImpl.java
 * @Description : 해촉 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmDismissAprvService")
public class RmDismissAprvServiceImpl extends EgovAbstractServiceImpl implements RmDismissAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissAprvServiceImpl.class);

	/** RmDismissAprvMapper */
	@Resource(name = "rmDismissAprvMapper")
	private RmDismissAprvMapper rmDismissAprvMapper;

	/**
	 * 해촉 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmDismissAprv(RmDismissAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmDismissAprvMapper.registRmDismissAprv(vo);
		return vo.getDismissNo();
	}

	/**
	 * 해촉 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmDismissAprv(RmDismissAprvVO vo) throws Exception {
		rmDismissAprvMapper.modifyRmDismissAprv(vo);
	}

	/**
	 * 해촉 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmDismissAprv(RmDismissAprvVO vo) throws Exception {
		rmDismissAprvMapper.removeRmDismissAprv(vo);
	}

	/**
	 * 해촉 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissAprvVO
	 * @return 조회한 해촉 결재
	 * @exception Exception
	 */
	@Override
	public RmDismissAprvVO retrieveRmDismissAprv(RmDismissAprvVO vo) throws Exception {
		RmDismissAprvVO resultVO = rmDismissAprvMapper.retrieveRmDismissAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해촉 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmDismissAprvList(CmmDefaultVO searchVO) throws Exception {
		return rmDismissAprvMapper.retrieveRmDismissAprvList(searchVO);
	}

	/**
	 * 해촉 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmDismissAprvListCnt(CmmDefaultVO searchVO) {
		return rmDismissAprvMapper.retrieveRmDismissAprvListCnt(searchVO);
	}

}
