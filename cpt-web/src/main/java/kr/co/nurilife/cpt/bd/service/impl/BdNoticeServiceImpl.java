package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdNoticeService;
import kr.co.nurilife.cpt.bd.service.BdNoticeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.bd.service.BdNoticeFlow;
import kr.co.nurilife.cpt.bd.service.BdNoticeValidator;

/**
 * @Class Name : BdNoticeServiceImpl.java
 * @Description : 공지사항 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     서준호         최초생성
 * @ 2020.12.24     조은비         CSR-2020-0331 정렬순서 변경
 * @ 2023.10.06     이정민         CSR-2023-0463 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdNoticeService")
public class BdNoticeServiceImpl extends EgovAbstractServiceImpl implements BdNoticeService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeServiceImpl.class);

	/** BdNoticeMapper */
	@Resource(name = "bdNoticeMapper")
	private BdNoticeMapper bdNoticeMapper;

	@Resource(name = "bdNoticeProcMapper")
	private BdNoticeProcMapper bdNoticeProcMapper;

	/**
	 * 공지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdNotice(BdNoticeVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(BdNoticeFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		BdNoticeValidator.check(vo);
		bdNoticeMapper.registBdNotice(vo);
		return vo.getNoticeNo();
	}

	/**
	 * 공지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdNotice(BdNoticeVO vo) throws Exception {
		BdNoticeVO saved = lock(vo);
		if (!BdNoticeFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(BdNoticeFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		BdNoticeValidator.check(vo);
		bdNoticeMapper.modifyBdNotice(vo);
	}

	/**
	 * 공지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdNotice(BdNoticeVO vo) throws Exception {
		BdNoticeVO saved = lock(vo);
		if (!BdNoticeFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + BdNoticeFlow.RULE.stateName(saved.getStatCd()));
		}
		bdNoticeMapper.removeBdNotice(vo);
	}

	/**
	 * 공지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeVO
	 * @return 조회한 공지사항
	 * @exception Exception
	 */
	@Override
	public BdNoticeVO retrieveBdNotice(BdNoticeVO vo) throws Exception {
		BdNoticeVO resultVO = bdNoticeMapper.retrieveBdNotice(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdNoticeList(CmmDefaultVO searchVO) throws Exception {
		return bdNoticeMapper.retrieveBdNoticeList(searchVO);
	}

	/**
	 * 공지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdNoticeListCnt(CmmDefaultVO searchVO) {
		return bdNoticeMapper.retrieveBdNoticeListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private BdNoticeVO lock(BdNoticeVO vo) throws Exception {
		BdNoticeVO saved = bdNoticeProcMapper.selectForUpdate(vo.getNoticeNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
