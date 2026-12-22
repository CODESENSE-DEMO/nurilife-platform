package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbCallbackService;
import kr.co.nurilife.ccs.cb.service.CbCallbackVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.cb.service.CbCallbackFlow;
import kr.co.nurilife.ccs.cb.service.CbCallbackValidator;

/**
 * @Class Name : CbCallbackServiceImpl.java
 * @Description : 콜백 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     서준호         최초생성
 * @ 2015.01.28     장혜린         CSR-2015-0799 권한 체크 추가
 * @ 2015.07.02     황보람         CSR-2015-0112 개인정보 마스킹 적용
 * @ 2021.11.05     장혜린         CSR-2021-0457 금감원 지적사항 반영
 * @ 2023.04.08     한승우         CSR-2023-0061 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbCallbackService")
public class CbCallbackServiceImpl extends EgovAbstractServiceImpl implements CbCallbackService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackServiceImpl.class);

	/** CbCallbackDAO */
	@Resource(name = "cbCallbackDAO")
	private CbCallbackDAO cbCallbackDAO;

	@Resource(name = "cbCallbackProcMapper")
	private CbCallbackProcMapper cbCallbackProcMapper;

	/**
	 * 콜백을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbCallback(CbCallbackVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CbCallbackFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CbCallbackValidator.check(vo);
		cbCallbackDAO.insertCbCallback(vo);
		return vo.getCallbackNo();
	}

	/**
	 * 콜백을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbCallback(CbCallbackVO vo) throws Exception {
		CbCallbackVO saved = lock(vo);
		if (!CbCallbackFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CbCallbackFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CbCallbackValidator.check(vo);
		cbCallbackDAO.updateCbCallback(vo);
	}

	/**
	 * 콜백을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbCallback(CbCallbackVO vo) throws Exception {
		CbCallbackVO saved = lock(vo);
		if (!CbCallbackFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CbCallbackFlow.RULE.stateName(saved.getStatCd()));
		}
		cbCallbackDAO.deleteCbCallback(vo);
	}

	/**
	 * 콜백을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackVO
	 * @return 조회한 콜백
	 * @exception Exception
	 */
	@Override
	public CbCallbackVO selectCbCallback(CbCallbackVO vo) throws Exception {
		CbCallbackVO resultVO = cbCallbackDAO.selectCbCallback(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜백 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbCallbackList(CmmDefaultVO searchVO) throws Exception {
		return cbCallbackDAO.selectCbCallbackList(searchVO);
	}

	/**
	 * 콜백 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbCallbackListTotCnt(CmmDefaultVO searchVO) {
		return cbCallbackDAO.selectCbCallbackListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CbCallbackVO lock(CbCallbackVO vo) throws Exception {
		CbCallbackVO saved = cbCallbackProcMapper.selectForUpdate(vo.getCallbackNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
