package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StEtlJobService;
import kr.co.nurilife.dws.st.service.StEtlJobVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.st.service.StEtlJobFlow;
import kr.co.nurilife.dws.st.service.StEtlJobValidator;

/**
 * @Class Name : StEtlJobServiceImpl.java
 * @Description : 적재작업 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     이정민         최초생성
 * @ 2018.02.06     한승우         CSR-2018-0599 화면 항목 변경
 * @ 2018.10.05     정수진         CSR-2018-0379 금감원 지적사항 반영
 * @ 2019.06.27     황보람         CSR-2019-0778 운영 오류 수정
 * @ 2022.03.13     권혁진         CSR-2022-0773 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stEtlJobService")
public class StEtlJobServiceImpl extends EgovAbstractServiceImpl implements StEtlJobService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobServiceImpl.class);

	/** StEtlJobMapper */
	@Resource(name = "stEtlJobMapper")
	private StEtlJobMapper stEtlJobMapper;

	@Resource(name = "stEtlJobProcMapper")
	private StEtlJobProcMapper stEtlJobProcMapper;

	/**
	 * 적재작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStEtlJob(StEtlJobVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(StEtlJobFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		StEtlJobValidator.check(vo);
		stEtlJobMapper.registStEtlJob(vo);
		return vo.getEtlJobNo();
	}

	/**
	 * 적재작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStEtlJob(StEtlJobVO vo) throws Exception {
		StEtlJobVO saved = lock(vo);
		if (!StEtlJobFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(StEtlJobFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		StEtlJobValidator.check(vo);
		stEtlJobMapper.modifyStEtlJob(vo);
	}

	/**
	 * 적재작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStEtlJob(StEtlJobVO vo) throws Exception {
		StEtlJobVO saved = lock(vo);
		if (!StEtlJobFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + StEtlJobFlow.RULE.stateName(saved.getStatCd()));
		}
		stEtlJobMapper.removeStEtlJob(vo);
	}

	/**
	 * 적재작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobVO
	 * @return 조회한 적재작업
	 * @exception Exception
	 */
	@Override
	public StEtlJobVO retrieveStEtlJob(StEtlJobVO vo) throws Exception {
		StEtlJobVO resultVO = stEtlJobMapper.retrieveStEtlJob(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 적재작업 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStEtlJobList(CmmDefaultVO searchVO) throws Exception {
		return stEtlJobMapper.retrieveStEtlJobList(searchVO);
	}

	/**
	 * 적재작업 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStEtlJobListCnt(CmmDefaultVO searchVO) {
		return stEtlJobMapper.retrieveStEtlJobListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private StEtlJobVO lock(StEtlJobVO vo) throws Exception {
		StEtlJobVO saved = stEtlJobProcMapper.selectForUpdate(vo.getEtlJobNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
