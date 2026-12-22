package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvFundDaySumService;
import kr.co.nurilife.fis.iv.service.IvFundDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvFundDaySumServiceImpl.java
 * @Description : 수익증권 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     조은비         최초생성
 * @ 2020.09.12     권혁진         CSR-2020-0855 차세대 전환 대응
 * @ 2024.11.15     신미경         CSR-2024-0079 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivFundDaySumService")
public class IvFundDaySumServiceImpl extends EgovAbstractServiceImpl implements IvFundDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundDaySumServiceImpl.class);

	/** IvFundDaySumDAO */
	@Resource(name = "ivFundDaySumDAO")
	private IvFundDaySumDAO ivFundDaySumDAO;

	/**
	 * 수익증권 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivFundDaySumDAO.insertIvFundDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 수익증권 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		ivFundDaySumDAO.updateIvFundDaySum(vo);
	}

	/**
	 * 수익증권 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		ivFundDaySumDAO.deleteIvFundDaySum(vo);
	}

	/**
	 * 수익증권 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundDaySumVO
	 * @return 조회한 수익증권 일집계
	 * @exception Exception
	 */
	@Override
	public IvFundDaySumVO selectIvFundDaySum(IvFundDaySumVO vo) throws Exception {
		IvFundDaySumVO resultVO = ivFundDaySumDAO.selectIvFundDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수익증권 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvFundDaySumList(CmmDefaultVO searchVO) throws Exception {
		return ivFundDaySumDAO.selectIvFundDaySumList(searchVO);
	}

	/**
	 * 수익증권 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvFundDaySumListTotCnt(CmmDefaultVO searchVO) {
		return ivFundDaySumDAO.selectIvFundDaySumListTotCnt(searchVO);
	}

}
