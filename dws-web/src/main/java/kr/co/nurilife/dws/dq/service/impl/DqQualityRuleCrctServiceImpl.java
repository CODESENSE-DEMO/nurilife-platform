package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityRuleCrctService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DqQualityRuleCrctServiceImpl.java
 * @Description : 품질규칙 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     서준호         최초생성
 * @ 2018.03.04     서준호         CSR-2018-0255 개인정보 마스킹 적용
 * @ 2019.09.11     김성훈         CSR-2019-0327 정렬순서 변경
 * @ 2022.05.14     김성훈         CSR-2022-0056 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityRuleCrctService")
public class DqQualityRuleCrctServiceImpl extends EgovAbstractServiceImpl implements DqQualityRuleCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleCrctServiceImpl.class);

	/** DqQualityRuleCrctMapper */
	@Resource(name = "dqQualityRuleCrctMapper")
	private DqQualityRuleCrctMapper dqQualityRuleCrctMapper;

	/**
	 * 품질규칙 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dqQualityRuleCrctMapper.registDqQualityRuleCrct(vo);
		return vo.getDqRuleNo();
	}

	/**
	 * 품질규칙 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception {
		dqQualityRuleCrctMapper.modifyDqQualityRuleCrct(vo);
	}

	/**
	 * 품질규칙 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception {
		dqQualityRuleCrctMapper.removeDqQualityRuleCrct(vo);
	}

	/**
	 * 품질규칙 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleCrctVO
	 * @return 조회한 품질규칙 정정
	 * @exception Exception
	 */
	@Override
	public DqQualityRuleCrctVO retrieveDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception {
		DqQualityRuleCrctVO resultVO = dqQualityRuleCrctMapper.retrieveDqQualityRuleCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질규칙 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityRuleCrctList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleCrctMapper.retrieveDqQualityRuleCrctList(searchVO);
	}

	/**
	 * 품질규칙 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityRuleCrctListCnt(CmmDefaultVO searchVO) {
		return dqQualityRuleCrctMapper.retrieveDqQualityRuleCrctListCnt(searchVO);
	}

}
