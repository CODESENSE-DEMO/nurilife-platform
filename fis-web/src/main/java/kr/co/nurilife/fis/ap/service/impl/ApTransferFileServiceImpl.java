package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApTransferFileService;
import kr.co.nurilife.fis.ap.service.ApTransferFileVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.ap.service.ApTransferFileFlow;
import kr.co.nurilife.fis.ap.service.ApTransferFileValidator;

/**
 * @Class Name : ApTransferFileServiceImpl.java
 * @Description : 이체파일 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     이정민         최초생성
 * @ 2014.10.01     오지은         CSR-2014-0119 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apTransferFileService")
public class ApTransferFileServiceImpl extends EgovAbstractServiceImpl implements ApTransferFileService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileServiceImpl.class);

	/** ApTransferFileDAO */
	@Resource(name = "apTransferFileDAO")
	private ApTransferFileDAO apTransferFileDAO;

	@Resource(name = "apTransferFileProcMapper")
	private ApTransferFileProcMapper apTransferFileProcMapper;

	/**
	 * 이체파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApTransferFile(ApTransferFileVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ApTransferFileFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ApTransferFileValidator.check(vo);
		apTransferFileDAO.insertApTransferFile(vo);
		return vo.getTransferNo();
	}

	/**
	 * 이체파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApTransferFile(ApTransferFileVO vo) throws Exception {
		ApTransferFileVO saved = lock(vo);
		if (!ApTransferFileFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ApTransferFileFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ApTransferFileValidator.check(vo);
		apTransferFileDAO.updateApTransferFile(vo);
	}

	/**
	 * 이체파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApTransferFile(ApTransferFileVO vo) throws Exception {
		ApTransferFileVO saved = lock(vo);
		if (!ApTransferFileFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ApTransferFileFlow.RULE.stateName(saved.getStatCd()));
		}
		apTransferFileDAO.deleteApTransferFile(vo);
	}

	/**
	 * 이체파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileVO
	 * @return 조회한 이체파일
	 * @exception Exception
	 */
	@Override
	public ApTransferFileVO selectApTransferFile(ApTransferFileVO vo) throws Exception {
		ApTransferFileVO resultVO = apTransferFileDAO.selectApTransferFile(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이체파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApTransferFileList(CmmDefaultVO searchVO) throws Exception {
		return apTransferFileDAO.selectApTransferFileList(searchVO);
	}

	/**
	 * 이체파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 총 갯수
	 * @exception
	 */
	@Override
	public int selectApTransferFileListTotCnt(CmmDefaultVO searchVO) {
		return apTransferFileDAO.selectApTransferFileListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ApTransferFileVO lock(ApTransferFileVO vo) throws Exception {
		ApTransferFileVO saved = apTransferFileProcMapper.selectForUpdate(vo.getTransferNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
