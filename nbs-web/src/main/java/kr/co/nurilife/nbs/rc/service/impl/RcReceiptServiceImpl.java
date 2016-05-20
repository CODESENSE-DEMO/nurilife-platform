package kr.co.nurilife.nbs.rc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.rc.service.RcReceiptService;
import kr.co.nurilife.nbs.rc.service.RcReceiptVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RcReceiptServiceImpl.java
 * @Description : 수납 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.17     오지은         최초생성
 * @ 2017.01.09     최동욱         CSR-2017-0238 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rcReceiptService")
public class RcReceiptServiceImpl extends EgovAbstractServiceImpl implements RcReceiptService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RcReceiptServiceImpl.class);

	/** RcReceiptMapper */
	@Resource(name = "rcReceiptMapper")
	private RcReceiptMapper rcReceiptMapper;

	/**
	 * 수납을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RcReceiptVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRcReceipt(RcReceiptVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		rcReceiptMapper.registRcReceipt(vo);
		return vo.getContNo();
	}

	/**
	 * 수납을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RcReceiptVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRcReceipt(RcReceiptVO vo) throws Exception {
		rcReceiptMapper.modifyRcReceipt(vo);
	}

	/**
	 * 수납을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RcReceiptVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRcReceipt(RcReceiptVO vo) throws Exception {
		rcReceiptMapper.removeRcReceipt(vo);
	}

	/**
	 * 수납을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcReceiptVO
	 * @return 조회한 수납
	 * @exception Exception
	 */
	@Override
	public RcReceiptVO retrieveRcReceipt(RcReceiptVO vo) throws Exception {
		RcReceiptVO resultVO = rcReceiptMapper.retrieveRcReceipt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수납 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수납 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRcReceiptList(CmmDefaultVO searchVO) throws Exception {
		return rcReceiptMapper.retrieveRcReceiptList(searchVO);
	}

	/**
	 * 수납 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수납 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRcReceiptListCnt(CmmDefaultVO searchVO) {
		return rcReceiptMapper.retrieveRcReceiptListCnt(searchVO);
	}

}
