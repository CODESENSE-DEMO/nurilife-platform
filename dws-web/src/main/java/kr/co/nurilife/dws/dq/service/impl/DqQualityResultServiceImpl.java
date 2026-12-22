package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityResultService;
import kr.co.nurilife.dws.dq.service.DqQualityResultVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.dq.service.DqQualityResultFlow;
import kr.co.nurilife.dws.dq.service.DqQualityResultValidator;

/**
 * @Class Name : DqQualityResultServiceImpl.java
 * @Description : 품질점검결과 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     장혜린         최초생성
 * @ 2019.10.19     김성훈         CSR-2019-0132 신규 상품 대응
 * @ 2022.02.11     서준호         CSR-2022-0176 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityResultService")
public class DqQualityResultServiceImpl extends EgovAbstractServiceImpl implements DqQualityResultService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultServiceImpl.class);

	/** DqQualityResultMapper */
	@Resource(name = "dqQualityResultMapper")
	private DqQualityResultMapper dqQualityResultMapper;

	@Resource(name = "dqQualityResultProcMapper")
	private DqQualityResultProcMapper dqQualityResultProcMapper;

	/**
	 * 품질점검결과을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityResult(DqQualityResultVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(DqQualityResultFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		DqQualityResultValidator.check(vo);
		dqQualityResultMapper.registDqQualityResult(vo);
		return vo.getDqResultNo();
	}

	/**
	 * 품질점검결과을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityResult(DqQualityResultVO vo) throws Exception {
		DqQualityResultVO saved = lock(vo);
		if (!DqQualityResultFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(DqQualityResultFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		DqQualityResultValidator.check(vo);
		dqQualityResultMapper.modifyDqQualityResult(vo);
	}

	/**
	 * 품질점검결과을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityResult(DqQualityResultVO vo) throws Exception {
		DqQualityResultVO saved = lock(vo);
		if (!DqQualityResultFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + DqQualityResultFlow.RULE.stateName(saved.getStatCd()));
		}
		dqQualityResultMapper.removeDqQualityResult(vo);
	}

	/**
	 * 품질점검결과을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultVO
	 * @return 조회한 품질점검결과
	 * @exception Exception
	 */
	@Override
	public DqQualityResultVO retrieveDqQualityResult(DqQualityResultVO vo) throws Exception {
		DqQualityResultVO resultVO = dqQualityResultMapper.retrieveDqQualityResult(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질점검결과 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityResultList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultMapper.retrieveDqQualityResultList(searchVO);
	}

	/**
	 * 품질점검결과 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityResultListCnt(CmmDefaultVO searchVO) {
		return dqQualityResultMapper.retrieveDqQualityResultListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private DqQualityResultVO lock(DqQualityResultVO vo) throws Exception {
		DqQualityResultVO saved = dqQualityResultProcMapper.selectForUpdate(vo.getDqResultNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
