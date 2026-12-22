package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvFundHistService;
import kr.co.nurilife.fis.iv.service.IvFundHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvFundHistServiceImpl.java
 * @Description : 수익증권 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     신미경         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivFundHistService")
public class IvFundHistServiceImpl extends EgovAbstractServiceImpl implements IvFundHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundHistServiceImpl.class);

	/** IvFundHistDAO */
	@Resource(name = "ivFundHistDAO")
	private IvFundHistDAO ivFundHistDAO;

	/**
	 * 수익증권 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvFundHist(IvFundHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivFundHistDAO.insertIvFundHist(vo);
		return vo.getFundNo();
	}

	/**
	 * 수익증권 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvFundHist(IvFundHistVO vo) throws Exception {
		ivFundHistDAO.updateIvFundHist(vo);
	}

	/**
	 * 수익증권 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvFundHist(IvFundHistVO vo) throws Exception {
		ivFundHistDAO.deleteIvFundHist(vo);
	}

	/**
	 * 수익증권 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundHistVO
	 * @return 조회한 수익증권 변경이력
	 * @exception Exception
	 */
	@Override
	public IvFundHistVO selectIvFundHist(IvFundHistVO vo) throws Exception {
		IvFundHistVO resultVO = ivFundHistDAO.selectIvFundHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수익증권 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvFundHistList(CmmDefaultVO searchVO) throws Exception {
		return ivFundHistDAO.selectIvFundHistList(searchVO);
	}

	/**
	 * 수익증권 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvFundHistListTotCnt(CmmDefaultVO searchVO) {
		return ivFundHistDAO.selectIvFundHistListTotCnt(searchVO);
	}

}
