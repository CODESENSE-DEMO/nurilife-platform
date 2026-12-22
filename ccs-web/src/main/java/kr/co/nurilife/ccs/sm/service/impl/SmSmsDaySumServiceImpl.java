package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmSmsDaySumService;
import kr.co.nurilife.ccs.sm.service.SmSmsDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmSmsDaySumServiceImpl.java
 * @Description : 문자발송 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     임재현         최초생성
 * @ 2015.11.11     한승우         CSR-2015-0836 예외처리 보완
 * @ 2019.02.18     이정민         CSR-2019-0542 금감원 지적사항 반영
 * @ 2020.07.01     김성훈         CSR-2020-0592 권한 체크 추가
 * @ 2021.09.08     황보람         CSR-2021-0790 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smSmsDaySumService")
public class SmSmsDaySumServiceImpl extends EgovAbstractServiceImpl implements SmSmsDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsDaySumServiceImpl.class);

	/** SmSmsDaySumDAO */
	@Resource(name = "smSmsDaySumDAO")
	private SmSmsDaySumDAO smSmsDaySumDAO;

	/**
	 * 문자발송 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smSmsDaySumDAO.insertSmSmsDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 문자발송 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		smSmsDaySumDAO.updateSmSmsDaySum(vo);
	}

	/**
	 * 문자발송 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		smSmsDaySumDAO.deleteSmSmsDaySum(vo);
	}

	/**
	 * 문자발송 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsDaySumVO
	 * @return 조회한 문자발송 일집계
	 * @exception Exception
	 */
	@Override
	public SmSmsDaySumVO selectSmSmsDaySum(SmSmsDaySumVO vo) throws Exception {
		SmSmsDaySumVO resultVO = smSmsDaySumDAO.selectSmSmsDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 문자발송 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmSmsDaySumList(CmmDefaultVO searchVO) throws Exception {
		return smSmsDaySumDAO.selectSmSmsDaySumList(searchVO);
	}

	/**
	 * 문자발송 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmSmsDaySumListTotCnt(CmmDefaultVO searchVO) {
		return smSmsDaySumDAO.selectSmSmsDaySumListTotCnt(searchVO);
	}

}
