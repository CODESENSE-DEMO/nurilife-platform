package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaPolicyReissueService;
import kr.co.nurilife.nbs.pa.service.PaPolicyReissueVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaPolicyReissueServiceImpl.java
 * @Description : 증권재발행 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.21     강민호         최초생성
 * @ 2022.10.24     장혜린         CSR-2022-0746 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paPolicyReissueService")
public class PaPolicyReissueServiceImpl extends EgovAbstractServiceImpl implements PaPolicyReissueService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaPolicyReissueServiceImpl.class);

	/** PaPolicyReissueMapper */
	@Resource(name = "paPolicyReissueMapper")
	private PaPolicyReissueMapper paPolicyReissueMapper;

	/**
	 * 증권재발행을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaPolicyReissueVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaPolicyReissue(PaPolicyReissueVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paPolicyReissueMapper.registPaPolicyReissue(vo);
		return vo.getContNo();
	}

	/**
	 * 증권재발행을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaPolicyReissueVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaPolicyReissue(PaPolicyReissueVO vo) throws Exception {
		paPolicyReissueMapper.modifyPaPolicyReissue(vo);
	}

	/**
	 * 증권재발행을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaPolicyReissueVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaPolicyReissue(PaPolicyReissueVO vo) throws Exception {
		paPolicyReissueMapper.removePaPolicyReissue(vo);
	}

	/**
	 * 증권재발행을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaPolicyReissueVO
	 * @return 조회한 증권재발행
	 * @exception Exception
	 */
	@Override
	public PaPolicyReissueVO retrievePaPolicyReissue(PaPolicyReissueVO vo) throws Exception {
		PaPolicyReissueVO resultVO = paPolicyReissueMapper.retrievePaPolicyReissue(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 증권재발행 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증권재발행 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaPolicyReissueList(CmmDefaultVO searchVO) throws Exception {
		return paPolicyReissueMapper.retrievePaPolicyReissueList(searchVO);
	}

	/**
	 * 증권재발행 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증권재발행 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaPolicyReissueListCnt(CmmDefaultVO searchVO) {
		return paPolicyReissueMapper.retrievePaPolicyReissueListCnt(searchVO);
	}

}
