package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityRuleAprvService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DqQualityRuleAprvServiceImpl.java
 * @Description : 품질규칙 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     정수진         최초생성
 * @ 2022.03.04     정수진         CSR-2022-0266 화면 항목 변경
 * @ 2022.07.23     오지은         CSR-2022-0822 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityRuleAprvService")
public class DqQualityRuleAprvServiceImpl extends EgovAbstractServiceImpl implements DqQualityRuleAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleAprvServiceImpl.class);

	/** DqQualityRuleAprvMapper */
	@Resource(name = "dqQualityRuleAprvMapper")
	private DqQualityRuleAprvMapper dqQualityRuleAprvMapper;

	/**
	 * 품질규칙 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dqQualityRuleAprvMapper.registDqQualityRuleAprv(vo);
		return vo.getDqRuleNo();
	}

	/**
	 * 품질규칙 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception {
		dqQualityRuleAprvMapper.modifyDqQualityRuleAprv(vo);
	}

	/**
	 * 품질규칙 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception {
		dqQualityRuleAprvMapper.removeDqQualityRuleAprv(vo);
	}

	/**
	 * 품질규칙 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleAprvVO
	 * @return 조회한 품질규칙 결재
	 * @exception Exception
	 */
	@Override
	public DqQualityRuleAprvVO retrieveDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception {
		DqQualityRuleAprvVO resultVO = dqQualityRuleAprvMapper.retrieveDqQualityRuleAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질규칙 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityRuleAprvList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleAprvMapper.retrieveDqQualityRuleAprvList(searchVO);
	}

	/**
	 * 품질규칙 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityRuleAprvListCnt(CmmDefaultVO searchVO) {
		return dqQualityRuleAprvMapper.retrieveDqQualityRuleAprvListCnt(searchVO);
	}

}
