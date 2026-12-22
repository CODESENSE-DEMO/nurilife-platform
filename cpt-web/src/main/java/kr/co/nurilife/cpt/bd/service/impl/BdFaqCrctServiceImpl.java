package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdFaqCrctService;
import kr.co.nurilife.cpt.bd.service.BdFaqCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdFaqCrctServiceImpl.java
 * @Description : 자주묻는질문 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     조은비         최초생성
 * @ 2021.03.13     강민호         CSR-2021-0041 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdFaqCrctService")
public class BdFaqCrctServiceImpl extends EgovAbstractServiceImpl implements BdFaqCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqCrctServiceImpl.class);

	/** BdFaqCrctMapper */
	@Resource(name = "bdFaqCrctMapper")
	private BdFaqCrctMapper bdFaqCrctMapper;

	/**
	 * 자주묻는질문 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdFaqCrct(BdFaqCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdFaqCrctMapper.registBdFaqCrct(vo);
		return vo.getFaqNo();
	}

	/**
	 * 자주묻는질문 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdFaqCrct(BdFaqCrctVO vo) throws Exception {
		bdFaqCrctMapper.modifyBdFaqCrct(vo);
	}

	/**
	 * 자주묻는질문 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdFaqCrct(BdFaqCrctVO vo) throws Exception {
		bdFaqCrctMapper.removeBdFaqCrct(vo);
	}

	/**
	 * 자주묻는질문 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqCrctVO
	 * @return 조회한 자주묻는질문 정정
	 * @exception Exception
	 */
	@Override
	public BdFaqCrctVO retrieveBdFaqCrct(BdFaqCrctVO vo) throws Exception {
		BdFaqCrctVO resultVO = bdFaqCrctMapper.retrieveBdFaqCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자주묻는질문 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdFaqCrctList(CmmDefaultVO searchVO) throws Exception {
		return bdFaqCrctMapper.retrieveBdFaqCrctList(searchVO);
	}

	/**
	 * 자주묻는질문 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdFaqCrctListCnt(CmmDefaultVO searchVO) {
		return bdFaqCrctMapper.retrieveBdFaqCrctListCnt(searchVO);
	}

}
