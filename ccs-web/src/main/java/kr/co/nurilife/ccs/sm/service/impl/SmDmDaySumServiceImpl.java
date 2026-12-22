package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmDmDaySumService;
import kr.co.nurilife.ccs.sm.service.SmDmDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmDmDaySumServiceImpl.java
 * @Description : 우편발송 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     서준호         최초생성
 * @ 2014.10.15     최동욱         CSR-2014-0139 정렬순서 변경
 * @ 2024.10.17     윤태식         CSR-2024-0290 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smDmDaySumService")
public class SmDmDaySumServiceImpl extends EgovAbstractServiceImpl implements SmDmDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmDaySumServiceImpl.class);

	/** SmDmDaySumDAO */
	@Resource(name = "smDmDaySumDAO")
	private SmDmDaySumDAO smDmDaySumDAO;

	/**
	 * 우편발송 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smDmDaySumDAO.insertSmDmDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 우편발송 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		smDmDaySumDAO.updateSmDmDaySum(vo);
	}

	/**
	 * 우편발송 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		smDmDaySumDAO.deleteSmDmDaySum(vo);
	}

	/**
	 * 우편발송 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmDaySumVO
	 * @return 조회한 우편발송 일집계
	 * @exception Exception
	 */
	@Override
	public SmDmDaySumVO selectSmDmDaySum(SmDmDaySumVO vo) throws Exception {
		SmDmDaySumVO resultVO = smDmDaySumDAO.selectSmDmDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 우편발송 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmDmDaySumList(CmmDefaultVO searchVO) throws Exception {
		return smDmDaySumDAO.selectSmDmDaySumList(searchVO);
	}

	/**
	 * 우편발송 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmDmDaySumListTotCnt(CmmDefaultVO searchVO) {
		return smDmDaySumDAO.selectSmDmDaySumListTotCnt(searchVO);
	}

}
