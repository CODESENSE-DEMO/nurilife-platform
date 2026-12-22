package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StChangeLogService;
import kr.co.nurilife.dws.st.service.StChangeLogVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.st.service.StChangeLogFlow;
import kr.co.nurilife.dws.st.service.StChangeLogValidator;

/**
 * @Class Name : StChangeLogServiceImpl.java
 * @Description : 변경분수집 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     권혁진         최초생성
 * @ 2019.04.18     황보람         CSR-2019-0372 조회조건 추가
 * @ 2020.05.04     임재현         CSR-2020-0446 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stChangeLogService")
public class StChangeLogServiceImpl extends EgovAbstractServiceImpl implements StChangeLogService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogServiceImpl.class);

	/** StChangeLogMapper */
	@Resource(name = "stChangeLogMapper")
	private StChangeLogMapper stChangeLogMapper;

	@Resource(name = "stChangeLogProcMapper")
	private StChangeLogProcMapper stChangeLogProcMapper;

	/**
	 * 변경분수집을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStChangeLog(StChangeLogVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(StChangeLogFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		StChangeLogValidator.check(vo);
		stChangeLogMapper.registStChangeLog(vo);
		return vo.getChangeLogNo();
	}

	/**
	 * 변경분수집을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStChangeLog(StChangeLogVO vo) throws Exception {
		StChangeLogVO saved = lock(vo);
		if (!StChangeLogFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(StChangeLogFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		StChangeLogValidator.check(vo);
		stChangeLogMapper.modifyStChangeLog(vo);
	}

	/**
	 * 변경분수집을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStChangeLog(StChangeLogVO vo) throws Exception {
		StChangeLogVO saved = lock(vo);
		if (!StChangeLogFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + StChangeLogFlow.RULE.stateName(saved.getStatCd()));
		}
		stChangeLogMapper.removeStChangeLog(vo);
	}

	/**
	 * 변경분수집을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogVO
	 * @return 조회한 변경분수집
	 * @exception Exception
	 */
	@Override
	public StChangeLogVO retrieveStChangeLog(StChangeLogVO vo) throws Exception {
		StChangeLogVO resultVO = stChangeLogMapper.retrieveStChangeLog(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 변경분수집 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStChangeLogList(CmmDefaultVO searchVO) throws Exception {
		return stChangeLogMapper.retrieveStChangeLogList(searchVO);
	}

	/**
	 * 변경분수집 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStChangeLogListCnt(CmmDefaultVO searchVO) {
		return stChangeLogMapper.retrieveStChangeLogListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private StChangeLogVO lock(StChangeLogVO vo) throws Exception {
		StChangeLogVO saved = stChangeLogProcMapper.selectForUpdate(vo.getChangeLogNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
