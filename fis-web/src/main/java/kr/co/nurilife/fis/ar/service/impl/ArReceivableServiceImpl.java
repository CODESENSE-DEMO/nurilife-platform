package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArReceivableService;
import kr.co.nurilife.fis.ar.service.ArReceivableVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.ar.service.ArReceivableFlow;
import kr.co.nurilife.fis.ar.service.ArReceivableValidator;

/**
 * @Class Name : ArReceivableServiceImpl.java
 * @Description : 미수채권 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     오지은         최초생성
 * @ 2014.01.23     박지영         CSR-2014-0677 개인정보 마스킹 적용
 * @ 2018.09.16     황보람         CSR-2018-0823 상품 개정 반영
 * @ 2018.10.12     신미경         CSR-2018-0132 신규 상품 대응
 * @ 2019.03.01     서준호         CSR-2019-0088 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arReceivableService")
public class ArReceivableServiceImpl extends EgovAbstractServiceImpl implements ArReceivableService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableServiceImpl.class);

	/** ArReceivableDAO */
	@Resource(name = "arReceivableDAO")
	private ArReceivableDAO arReceivableDAO;

	@Resource(name = "arReceivableProcMapper")
	private ArReceivableProcMapper arReceivableProcMapper;

	/**
	 * 미수채권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArReceivable(ArReceivableVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ArReceivableFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ArReceivableValidator.check(vo);
		arReceivableDAO.insertArReceivable(vo);
		return vo.getRecvNo();
	}

	/**
	 * 미수채권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArReceivable(ArReceivableVO vo) throws Exception {
		ArReceivableVO saved = lock(vo);
		if (!ArReceivableFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ArReceivableFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ArReceivableValidator.check(vo);
		arReceivableDAO.updateArReceivable(vo);
	}

	/**
	 * 미수채권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArReceivable(ArReceivableVO vo) throws Exception {
		ArReceivableVO saved = lock(vo);
		if (!ArReceivableFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ArReceivableFlow.RULE.stateName(saved.getStatCd()));
		}
		arReceivableDAO.deleteArReceivable(vo);
	}

	/**
	 * 미수채권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableVO
	 * @return 조회한 미수채권
	 * @exception Exception
	 */
	@Override
	public ArReceivableVO selectArReceivable(ArReceivableVO vo) throws Exception {
		ArReceivableVO resultVO = arReceivableDAO.selectArReceivable(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미수채권 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArReceivableList(CmmDefaultVO searchVO) throws Exception {
		return arReceivableDAO.selectArReceivableList(searchVO);
	}

	/**
	 * 미수채권 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 총 갯수
	 * @exception
	 */
	@Override
	public int selectArReceivableListTotCnt(CmmDefaultVO searchVO) {
		return arReceivableDAO.selectArReceivableListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ArReceivableVO lock(ArReceivableVO vo) throws Exception {
		ArReceivableVO saved = arReceivableProcMapper.selectForUpdate(vo.getRecvNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
