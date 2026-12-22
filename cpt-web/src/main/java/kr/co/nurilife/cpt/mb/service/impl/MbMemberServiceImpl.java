package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbMemberService;
import kr.co.nurilife.cpt.mb.service.MbMemberVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.mb.service.MbMemberFlow;
import kr.co.nurilife.cpt.mb.service.MbMemberValidator;

/**
 * @Class Name : MbMemberServiceImpl.java
 * @Description : 포털회원 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     임재현         최초생성
 * @ 2019.09.16     이정민         CSR-2019-0371 권한 체크 추가
 * @ 2021.05.13     임재현         CSR-2021-0224 신규 상품 대응
 * @ 2022.09.08     권혁진         CSR-2022-0630 조회조건 추가
 * @ 2023.10.23     조은비         CSR-2023-0155 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbMemberService")
public class MbMemberServiceImpl extends EgovAbstractServiceImpl implements MbMemberService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberServiceImpl.class);

	/** MbMemberMapper */
	@Resource(name = "mbMemberMapper")
	private MbMemberMapper mbMemberMapper;

	@Resource(name = "mbMemberProcMapper")
	private MbMemberProcMapper mbMemberProcMapper;

	/**
	 * 포털회원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbMemberVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbMember(MbMemberVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(MbMemberFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		MbMemberValidator.check(vo);
		mbMemberMapper.registMbMember(vo);
		return vo.getMemberNo();
	}

	/**
	 * 포털회원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbMemberVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbMember(MbMemberVO vo) throws Exception {
		MbMemberVO saved = lock(vo);
		if (!MbMemberFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(MbMemberFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		MbMemberValidator.check(vo);
		mbMemberMapper.modifyMbMember(vo);
	}

	/**
	 * 포털회원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbMemberVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbMember(MbMemberVO vo) throws Exception {
		MbMemberVO saved = lock(vo);
		if (!MbMemberFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + MbMemberFlow.RULE.stateName(saved.getStatCd()));
		}
		mbMemberMapper.removeMbMember(vo);
	}

	/**
	 * 포털회원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberVO
	 * @return 조회한 포털회원
	 * @exception Exception
	 */
	@Override
	public MbMemberVO retrieveMbMember(MbMemberVO vo) throws Exception {
		MbMemberVO resultVO = mbMemberMapper.retrieveMbMember(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 포털회원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbMemberList(CmmDefaultVO searchVO) throws Exception {
		return mbMemberMapper.retrieveMbMemberList(searchVO);
	}

	/**
	 * 포털회원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbMemberListCnt(CmmDefaultVO searchVO) {
		return mbMemberMapper.retrieveMbMemberListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private MbMemberVO lock(MbMemberVO vo) throws Exception {
		MbMemberVO saved = mbMemberProcMapper.selectForUpdate(vo.getMemberNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
