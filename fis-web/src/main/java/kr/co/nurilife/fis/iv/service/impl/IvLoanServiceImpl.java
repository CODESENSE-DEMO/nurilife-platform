package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvLoanService;
import kr.co.nurilife.fis.iv.service.IvLoanVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.iv.service.IvLoanFlow;
import kr.co.nurilife.fis.iv.service.IvLoanValidator;

/**
 * @Class Name : IvLoanServiceImpl.java
 * @Description : 대출자산 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     오지은         최초생성
 * @ 2017.11.08     오지은         CSR-2017-0761 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivLoanService")
public class IvLoanServiceImpl extends EgovAbstractServiceImpl implements IvLoanService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanServiceImpl.class);

	/** IvLoanDAO */
	@Resource(name = "ivLoanDAO")
	private IvLoanDAO ivLoanDAO;

	@Resource(name = "ivLoanProcMapper")
	private IvLoanProcMapper ivLoanProcMapper;

	/**
	 * 대출자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvLoan(IvLoanVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(IvLoanFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		IvLoanValidator.check(vo);
		ivLoanDAO.insertIvLoan(vo);
		return vo.getLoanNo();
	}

	/**
	 * 대출자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvLoan(IvLoanVO vo) throws Exception {
		IvLoanVO saved = lock(vo);
		if (!IvLoanFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(IvLoanFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		IvLoanValidator.check(vo);
		ivLoanDAO.updateIvLoan(vo);
	}

	/**
	 * 대출자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvLoan(IvLoanVO vo) throws Exception {
		IvLoanVO saved = lock(vo);
		if (!IvLoanFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + IvLoanFlow.RULE.stateName(saved.getStatCd()));
		}
		ivLoanDAO.deleteIvLoan(vo);
	}

	/**
	 * 대출자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanVO
	 * @return 조회한 대출자산
	 * @exception Exception
	 */
	@Override
	public IvLoanVO selectIvLoan(IvLoanVO vo) throws Exception {
		IvLoanVO resultVO = ivLoanDAO.selectIvLoan(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 대출자산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvLoanList(CmmDefaultVO searchVO) throws Exception {
		return ivLoanDAO.selectIvLoanList(searchVO);
	}

	/**
	 * 대출자산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvLoanListTotCnt(CmmDefaultVO searchVO) {
		return ivLoanDAO.selectIvLoanListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private IvLoanVO lock(IvLoanVO vo) throws Exception {
		IvLoanVO saved = ivLoanProcMapper.selectForUpdate(vo.getLoanNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
