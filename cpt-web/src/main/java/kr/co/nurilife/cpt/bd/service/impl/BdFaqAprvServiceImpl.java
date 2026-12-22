package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdFaqAprvService;
import kr.co.nurilife.cpt.bd.service.BdFaqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdFaqAprvServiceImpl.java
 * @Description : 자주묻는질문 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     오지은         최초생성
 * @ 2019.07.26     김성훈         CSR-2019-0131 운영 오류 수정
 * @ 2023.10.11     한승우         CSR-2023-0796 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdFaqAprvService")
public class BdFaqAprvServiceImpl extends EgovAbstractServiceImpl implements BdFaqAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqAprvServiceImpl.class);

	/** BdFaqAprvMapper */
	@Resource(name = "bdFaqAprvMapper")
	private BdFaqAprvMapper bdFaqAprvMapper;

	/**
	 * 자주묻는질문 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdFaqAprv(BdFaqAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdFaqAprvMapper.registBdFaqAprv(vo);
		return vo.getFaqNo();
	}

	/**
	 * 자주묻는질문 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdFaqAprv(BdFaqAprvVO vo) throws Exception {
		bdFaqAprvMapper.modifyBdFaqAprv(vo);
	}

	/**
	 * 자주묻는질문 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdFaqAprv(BdFaqAprvVO vo) throws Exception {
		bdFaqAprvMapper.removeBdFaqAprv(vo);
	}

	/**
	 * 자주묻는질문 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqAprvVO
	 * @return 조회한 자주묻는질문 결재
	 * @exception Exception
	 */
	@Override
	public BdFaqAprvVO retrieveBdFaqAprv(BdFaqAprvVO vo) throws Exception {
		BdFaqAprvVO resultVO = bdFaqAprvMapper.retrieveBdFaqAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자주묻는질문 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdFaqAprvList(CmmDefaultVO searchVO) throws Exception {
		return bdFaqAprvMapper.retrieveBdFaqAprvList(searchVO);
	}

	/**
	 * 자주묻는질문 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdFaqAprvListCnt(CmmDefaultVO searchVO) {
		return bdFaqAprvMapper.retrieveBdFaqAprvListCnt(searchVO);
	}

}
