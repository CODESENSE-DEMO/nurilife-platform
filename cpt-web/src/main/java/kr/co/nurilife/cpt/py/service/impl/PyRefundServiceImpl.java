package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyRefundService;
import kr.co.nurilife.cpt.py.service.PyRefundVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.py.service.PyRefundFlow;
import kr.co.nurilife.cpt.py.service.PyRefundValidator;

/**
 * @Class Name : PyRefundServiceImpl.java
 * @Description : 환급금지급 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     임재현         최초생성
 * @ 2019.12.09     김성훈         CSR-2019-0095 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyRefundService")
public class PyRefundServiceImpl extends EgovAbstractServiceImpl implements PyRefundService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundServiceImpl.class);

	/** PyRefundMapper */
	@Resource(name = "pyRefundMapper")
	private PyRefundMapper pyRefundMapper;

	@Resource(name = "pyRefundProcMapper")
	private PyRefundProcMapper pyRefundProcMapper;

	/**
	 * 환급금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyRefund(PyRefundVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(PyRefundFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		PyRefundValidator.check(vo);
		pyRefundMapper.registPyRefund(vo);
		return vo.getRefundNo();
	}

	/**
	 * 환급금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyRefund(PyRefundVO vo) throws Exception {
		PyRefundVO saved = lock(vo);
		if (!PyRefundFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(PyRefundFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		PyRefundValidator.check(vo);
		pyRefundMapper.modifyPyRefund(vo);
	}

	/**
	 * 환급금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyRefund(PyRefundVO vo) throws Exception {
		PyRefundVO saved = lock(vo);
		if (!PyRefundFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + PyRefundFlow.RULE.stateName(saved.getStatCd()));
		}
		pyRefundMapper.removePyRefund(vo);
	}

	/**
	 * 환급금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundVO
	 * @return 조회한 환급금지급
	 * @exception Exception
	 */
	@Override
	public PyRefundVO retrievePyRefund(PyRefundVO vo) throws Exception {
		PyRefundVO resultVO = pyRefundMapper.retrievePyRefund(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환급금지급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyRefundList(CmmDefaultVO searchVO) throws Exception {
		return pyRefundMapper.retrievePyRefundList(searchVO);
	}

	/**
	 * 환급금지급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyRefundListCnt(CmmDefaultVO searchVO) {
		return pyRefundMapper.retrievePyRefundListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private PyRefundVO lock(PyRefundVO vo) throws Exception {
		PyRefundVO saved = pyRefundProcMapper.selectForUpdate(vo.getRefundNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
