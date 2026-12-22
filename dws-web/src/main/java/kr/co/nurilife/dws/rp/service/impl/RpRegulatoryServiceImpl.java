package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpRegulatoryService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.rp.service.RpRegulatoryFlow;
import kr.co.nurilife.dws.rp.service.RpRegulatoryValidator;

/**
 * @Class Name : RpRegulatoryServiceImpl.java
 * @Description : 감독보고 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     서준호         최초생성
 * @ 2023.05.03     최동욱         CSR-2023-0493 불필요 로그 정리
 * @ 2024.02.28     박지영         CSR-2024-0859 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpRegulatoryService")
public class RpRegulatoryServiceImpl extends EgovAbstractServiceImpl implements RpRegulatoryService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryServiceImpl.class);

	/** RpRegulatoryMapper */
	@Resource(name = "rpRegulatoryMapper")
	private RpRegulatoryMapper rpRegulatoryMapper;

	@Resource(name = "rpRegulatoryProcMapper")
	private RpRegulatoryProcMapper rpRegulatoryProcMapper;

	/**
	 * 감독보고을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpRegulatory(RpRegulatoryVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RpRegulatoryFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RpRegulatoryValidator.check(vo);
		rpRegulatoryMapper.registRpRegulatory(vo);
		return vo.getRegReportNo();
	}

	/**
	 * 감독보고을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpRegulatory(RpRegulatoryVO vo) throws Exception {
		RpRegulatoryVO saved = lock(vo);
		if (!RpRegulatoryFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RpRegulatoryFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RpRegulatoryValidator.check(vo);
		rpRegulatoryMapper.modifyRpRegulatory(vo);
	}

	/**
	 * 감독보고을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpRegulatory(RpRegulatoryVO vo) throws Exception {
		RpRegulatoryVO saved = lock(vo);
		if (!RpRegulatoryFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RpRegulatoryFlow.RULE.stateName(saved.getStatCd()));
		}
		rpRegulatoryMapper.removeRpRegulatory(vo);
	}

	/**
	 * 감독보고을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryVO
	 * @return 조회한 감독보고
	 * @exception Exception
	 */
	@Override
	public RpRegulatoryVO retrieveRpRegulatory(RpRegulatoryVO vo) throws Exception {
		RpRegulatoryVO resultVO = rpRegulatoryMapper.retrieveRpRegulatory(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 감독보고 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpRegulatoryList(CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryMapper.retrieveRpRegulatoryList(searchVO);
	}

	/**
	 * 감독보고 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpRegulatoryListCnt(CmmDefaultVO searchVO) {
		return rpRegulatoryMapper.retrieveRpRegulatoryListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RpRegulatoryVO lock(RpRegulatoryVO vo) throws Exception {
		RpRegulatoryVO saved = rpRegulatoryProcMapper.selectForUpdate(vo.getRegReportNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
