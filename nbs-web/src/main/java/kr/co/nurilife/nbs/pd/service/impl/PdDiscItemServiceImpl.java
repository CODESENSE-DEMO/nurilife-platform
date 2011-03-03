package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pd.service.PdDiscItemService;
import kr.co.nurilife.nbs.pd.service.PdDiscItemVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PdDiscItemServiceImpl.java
 * @Description : 고지항목 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.28     이정민         최초생성
 * @ 2022.08.18     박지영         CSR-2022-0653 예외처리 보완
 * @ 2023.11.06     이정민         CSR-2023-0560 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pdDiscItemService")
public class PdDiscItemServiceImpl extends EgovAbstractServiceImpl implements PdDiscItemService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdDiscItemServiceImpl.class);

	/** PdDiscItemDAO */
	@Resource(name = "pdDiscItemDAO")
	private PdDiscItemDAO pdDiscItemDAO;

	/**
	 * 고지항목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdDiscItemVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertPdDiscItem(PdDiscItemVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pdDiscItemDAO.insertPdDiscItem(vo);
		return vo.getDiscItemCd();
	}

	/**
	 * 고지항목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdDiscItemVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updatePdDiscItem(PdDiscItemVO vo) throws Exception {
		pdDiscItemDAO.updatePdDiscItem(vo);
	}

	/**
	 * 고지항목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdDiscItemVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deletePdDiscItem(PdDiscItemVO vo) throws Exception {
		pdDiscItemDAO.deletePdDiscItem(vo);
	}

	/**
	 * 고지항목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdDiscItemVO
	 * @return 조회한 고지항목
	 * @exception Exception
	 */
	@Override
	public PdDiscItemVO selectPdDiscItem(PdDiscItemVO vo) throws Exception {
		PdDiscItemVO resultVO = pdDiscItemDAO.selectPdDiscItem(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고지항목 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지항목 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectPdDiscItemList(CmmDefaultVO searchVO) throws Exception {
		return pdDiscItemDAO.selectPdDiscItemList(searchVO);
	}

	/**
	 * 고지항목 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지항목 총 갯수
	 * @exception
	 */
	@Override
	public int selectPdDiscItemListTotCnt(CmmDefaultVO searchVO) {
		return pdDiscItemDAO.selectPdDiscItemListTotCnt(searchVO);
	}

}
