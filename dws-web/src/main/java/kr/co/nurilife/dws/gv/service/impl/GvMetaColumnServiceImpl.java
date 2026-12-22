package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvMetaColumnService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.gv.service.GvMetaColumnFlow;
import kr.co.nurilife.dws.gv.service.GvMetaColumnValidator;

/**
 * @Class Name : GvMetaColumnServiceImpl.java
 * @Description : 컬럼메타 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     오지은         최초생성
 * @ 2020.01.25     최동욱         CSR-2020-0464 신규 상품 대응
 * @ 2021.12.05     임재현         CSR-2021-0617 화면 항목 변경
 * @ 2023.10.08     오지은         CSR-2023-0762 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvMetaColumnService")
public class GvMetaColumnServiceImpl extends EgovAbstractServiceImpl implements GvMetaColumnService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnServiceImpl.class);

	/** GvMetaColumnMapper */
	@Resource(name = "gvMetaColumnMapper")
	private GvMetaColumnMapper gvMetaColumnMapper;

	@Resource(name = "gvMetaColumnProcMapper")
	private GvMetaColumnProcMapper gvMetaColumnProcMapper;

	/**
	 * 컬럼메타을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvMetaColumn(GvMetaColumnVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(GvMetaColumnFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		GvMetaColumnValidator.check(vo);
		gvMetaColumnMapper.registGvMetaColumn(vo);
		return vo.getMetaNo();
	}

	/**
	 * 컬럼메타을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvMetaColumn(GvMetaColumnVO vo) throws Exception {
		GvMetaColumnVO saved = lock(vo);
		if (!GvMetaColumnFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(GvMetaColumnFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		GvMetaColumnValidator.check(vo);
		gvMetaColumnMapper.modifyGvMetaColumn(vo);
	}

	/**
	 * 컬럼메타을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvMetaColumn(GvMetaColumnVO vo) throws Exception {
		GvMetaColumnVO saved = lock(vo);
		if (!GvMetaColumnFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + GvMetaColumnFlow.RULE.stateName(saved.getStatCd()));
		}
		gvMetaColumnMapper.removeGvMetaColumn(vo);
	}

	/**
	 * 컬럼메타을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnVO
	 * @return 조회한 컬럼메타
	 * @exception Exception
	 */
	@Override
	public GvMetaColumnVO retrieveGvMetaColumn(GvMetaColumnVO vo) throws Exception {
		GvMetaColumnVO resultVO = gvMetaColumnMapper.retrieveGvMetaColumn(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 컬럼메타 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvMetaColumnList(CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnMapper.retrieveGvMetaColumnList(searchVO);
	}

	/**
	 * 컬럼메타 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvMetaColumnListCnt(CmmDefaultVO searchVO) {
		return gvMetaColumnMapper.retrieveGvMetaColumnListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private GvMetaColumnVO lock(GvMetaColumnVO vo) throws Exception {
		GvMetaColumnVO saved = gvMetaColumnProcMapper.selectForUpdate(vo.getMetaNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
