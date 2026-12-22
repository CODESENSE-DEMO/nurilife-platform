package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdFaqService;
import kr.co.nurilife.cpt.bd.service.BdFaqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.bd.service.BdFaqFlow;
import kr.co.nurilife.cpt.bd.service.BdFaqValidator;

/**
 * @Class Name : BdFaqServiceImpl.java
 * @Description : 자주묻는질문 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     이정민         최초생성
 * @ 2020.05.18     황보람         CSR-2020-0420 차세대 전환 대응
 * @ 2022.06.16     임재현         CSR-2022-0293 예외처리 보완
 * @ 2024.04.03     한승우         CSR-2024-0135 예외처리 보완
 * @ 2024.05.26     한승우         CSR-2024-0127 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdFaqService")
public class BdFaqServiceImpl extends EgovAbstractServiceImpl implements BdFaqService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqServiceImpl.class);

	/** BdFaqMapper */
	@Resource(name = "bdFaqMapper")
	private BdFaqMapper bdFaqMapper;

	@Resource(name = "bdFaqProcMapper")
	private BdFaqProcMapper bdFaqProcMapper;

	/**
	 * 자주묻는질문을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdFaq(BdFaqVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(BdFaqFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		BdFaqValidator.check(vo);
		bdFaqMapper.registBdFaq(vo);
		return vo.getFaqNo();
	}

	/**
	 * 자주묻는질문을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdFaq(BdFaqVO vo) throws Exception {
		BdFaqVO saved = lock(vo);
		if (!BdFaqFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(BdFaqFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		BdFaqValidator.check(vo);
		bdFaqMapper.modifyBdFaq(vo);
	}

	/**
	 * 자주묻는질문을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdFaq(BdFaqVO vo) throws Exception {
		BdFaqVO saved = lock(vo);
		if (!BdFaqFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + BdFaqFlow.RULE.stateName(saved.getStatCd()));
		}
		bdFaqMapper.removeBdFaq(vo);
	}

	/**
	 * 자주묻는질문을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqVO
	 * @return 조회한 자주묻는질문
	 * @exception Exception
	 */
	@Override
	public BdFaqVO retrieveBdFaq(BdFaqVO vo) throws Exception {
		BdFaqVO resultVO = bdFaqMapper.retrieveBdFaq(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자주묻는질문 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdFaqList(CmmDefaultVO searchVO) throws Exception {
		return bdFaqMapper.retrieveBdFaqList(searchVO);
	}

	/**
	 * 자주묻는질문 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdFaqListCnt(CmmDefaultVO searchVO) {
		return bdFaqMapper.retrieveBdFaqListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private BdFaqVO lock(BdFaqVO vo) throws Exception {
		BdFaqVO saved = bdFaqProcMapper.selectForUpdate(vo.getFaqNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
