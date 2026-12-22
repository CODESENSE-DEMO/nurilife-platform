package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactContractService;
import kr.co.nurilife.dws.ft.service.FtFactContractVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.ft.service.FtFactContractFlow;
import kr.co.nurilife.dws.ft.service.FtFactContractValidator;

/**
 * @Class Name : FtFactContractServiceImpl.java
 * @Description : 계약팩트 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     장혜린         최초생성
 * @ 2020.06.15     한승우         CSR-2020-0372 조회조건 추가
 * @ 2020.07.15     이정민         CSR-2020-0326 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactContractService")
public class FtFactContractServiceImpl extends EgovAbstractServiceImpl implements FtFactContractService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractServiceImpl.class);

	/** FtFactContractMapper */
	@Resource(name = "ftFactContractMapper")
	private FtFactContractMapper ftFactContractMapper;

	@Resource(name = "ftFactContractProcMapper")
	private FtFactContractProcMapper ftFactContractProcMapper;

	/**
	 * 계약팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactContract(FtFactContractVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(FtFactContractFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		FtFactContractValidator.check(vo);
		ftFactContractMapper.registFtFactContract(vo);
		return vo.getFactContNo();
	}

	/**
	 * 계약팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactContract(FtFactContractVO vo) throws Exception {
		FtFactContractVO saved = lock(vo);
		if (!FtFactContractFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(FtFactContractFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		FtFactContractValidator.check(vo);
		ftFactContractMapper.modifyFtFactContract(vo);
	}

	/**
	 * 계약팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactContract(FtFactContractVO vo) throws Exception {
		FtFactContractVO saved = lock(vo);
		if (!FtFactContractFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + FtFactContractFlow.RULE.stateName(saved.getStatCd()));
		}
		ftFactContractMapper.removeFtFactContract(vo);
	}

	/**
	 * 계약팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractVO
	 * @return 조회한 계약팩트
	 * @exception Exception
	 */
	@Override
	public FtFactContractVO retrieveFtFactContract(FtFactContractVO vo) throws Exception {
		FtFactContractVO resultVO = ftFactContractMapper.retrieveFtFactContract(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약팩트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactContractList(CmmDefaultVO searchVO) throws Exception {
		return ftFactContractMapper.retrieveFtFactContractList(searchVO);
	}

	/**
	 * 계약팩트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactContractListCnt(CmmDefaultVO searchVO) {
		return ftFactContractMapper.retrieveFtFactContractListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private FtFactContractVO lock(FtFactContractVO vo) throws Exception {
		FtFactContractVO saved = ftFactContractProcMapper.selectForUpdate(vo.getFactContNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
