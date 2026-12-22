package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaAssetService;
import kr.co.nurilife.fis.fa.service.FaAssetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.fa.service.FaAssetFlow;
import kr.co.nurilife.fis.fa.service.FaAssetValidator;

/**
 * @Class Name : FaAssetServiceImpl.java
 * @Description : 고정자산 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     김성훈         최초생성
 * @ 2013.12.03     권혁진         CSR-2013-0749 운영 오류 수정
 * @ 2015.11.10     신미경         CSR-2015-0021 검색조건 기본값 변경
 * @ 2016.05.03     한승우         CSR-2016-0322 불필요 로그 정리
 * @ 2019.03.06     오지은         CSR-2019-0241 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faAssetService")
public class FaAssetServiceImpl extends EgovAbstractServiceImpl implements FaAssetService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetServiceImpl.class);

	/** FaAssetDAO */
	@Resource(name = "faAssetDAO")
	private FaAssetDAO faAssetDAO;

	@Resource(name = "faAssetProcMapper")
	private FaAssetProcMapper faAssetProcMapper;

	/**
	 * 고정자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaAsset(FaAssetVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(FaAssetFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		FaAssetValidator.check(vo);
		faAssetDAO.insertFaAsset(vo);
		return vo.getAssetNo();
	}

	/**
	 * 고정자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaAsset(FaAssetVO vo) throws Exception {
		FaAssetVO saved = lock(vo);
		if (!FaAssetFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(FaAssetFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		FaAssetValidator.check(vo);
		faAssetDAO.updateFaAsset(vo);
	}

	/**
	 * 고정자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaAsset(FaAssetVO vo) throws Exception {
		FaAssetVO saved = lock(vo);
		if (!FaAssetFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + FaAssetFlow.RULE.stateName(saved.getStatCd()));
		}
		faAssetDAO.deleteFaAsset(vo);
	}

	/**
	 * 고정자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetVO
	 * @return 조회한 고정자산
	 * @exception Exception
	 */
	@Override
	public FaAssetVO selectFaAsset(FaAssetVO vo) throws Exception {
		FaAssetVO resultVO = faAssetDAO.selectFaAsset(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고정자산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaAssetList(CmmDefaultVO searchVO) throws Exception {
		return faAssetDAO.selectFaAssetList(searchVO);
	}

	/**
	 * 고정자산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaAssetListTotCnt(CmmDefaultVO searchVO) {
		return faAssetDAO.selectFaAssetListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private FaAssetVO lock(FaAssetVO vo) throws Exception {
		FaAssetVO saved = faAssetProcMapper.selectForUpdate(vo.getAssetNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
