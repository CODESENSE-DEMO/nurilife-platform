package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyCertIssueService;
import kr.co.nurilife.cpt.my.service.MyCertIssueVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.my.service.MyCertIssueFlow;
import kr.co.nurilife.cpt.my.service.MyCertIssueValidator;

/**
 * @Class Name : MyCertIssueServiceImpl.java
 * @Description : 증명서발급 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     권혁진         최초생성
 * @ 2019.08.03     신미경         CSR-2019-0343 권한 체크 추가
 * @ 2020.06.25     정수진         CSR-2020-0188 예외처리 보완
 * @ 2024.12.16     장혜린         CSR-2024-0648 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myCertIssueService")
public class MyCertIssueServiceImpl extends EgovAbstractServiceImpl implements MyCertIssueService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueServiceImpl.class);

	/** MyCertIssueMapper */
	@Resource(name = "myCertIssueMapper")
	private MyCertIssueMapper myCertIssueMapper;

	@Resource(name = "myCertIssueProcMapper")
	private MyCertIssueProcMapper myCertIssueProcMapper;

	/**
	 * 증명서발급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyCertIssue(MyCertIssueVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(MyCertIssueFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		MyCertIssueValidator.check(vo);
		myCertIssueMapper.registMyCertIssue(vo);
		return vo.getCertNo();
	}

	/**
	 * 증명서발급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyCertIssue(MyCertIssueVO vo) throws Exception {
		MyCertIssueVO saved = lock(vo);
		if (!MyCertIssueFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(MyCertIssueFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		MyCertIssueValidator.check(vo);
		myCertIssueMapper.modifyMyCertIssue(vo);
	}

	/**
	 * 증명서발급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyCertIssue(MyCertIssueVO vo) throws Exception {
		MyCertIssueVO saved = lock(vo);
		if (!MyCertIssueFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + MyCertIssueFlow.RULE.stateName(saved.getStatCd()));
		}
		myCertIssueMapper.removeMyCertIssue(vo);
	}

	/**
	 * 증명서발급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueVO
	 * @return 조회한 증명서발급
	 * @exception Exception
	 */
	@Override
	public MyCertIssueVO retrieveMyCertIssue(MyCertIssueVO vo) throws Exception {
		MyCertIssueVO resultVO = myCertIssueMapper.retrieveMyCertIssue(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 증명서발급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyCertIssueList(CmmDefaultVO searchVO) throws Exception {
		return myCertIssueMapper.retrieveMyCertIssueList(searchVO);
	}

	/**
	 * 증명서발급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyCertIssueListCnt(CmmDefaultVO searchVO) {
		return myCertIssueMapper.retrieveMyCertIssueListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private MyCertIssueVO lock(MyCertIssueVO vo) throws Exception {
		MyCertIssueVO saved = myCertIssueProcMapper.selectForUpdate(vo.getCertNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
