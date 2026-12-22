package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeCrctService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbTermsAgreeCrctServiceImpl.java
 * @Description : 약관동의 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     이정민         최초생성
 * @ 2019.08.02     김성훈         CSR-2019-0634 금감원 지적사항 반영
 * @ 2022.04.06     권혁진         CSR-2022-0879 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbTermsAgreeCrctService")
public class MbTermsAgreeCrctServiceImpl extends EgovAbstractServiceImpl implements MbTermsAgreeCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeCrctServiceImpl.class);

	/** MbTermsAgreeCrctMapper */
	@Resource(name = "mbTermsAgreeCrctMapper")
	private MbTermsAgreeCrctMapper mbTermsAgreeCrctMapper;

	/**
	 * 약관동의 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbTermsAgreeCrctMapper.registMbTermsAgreeCrct(vo);
		return vo.getAgreeNo();
	}

	/**
	 * 약관동의 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception {
		mbTermsAgreeCrctMapper.modifyMbTermsAgreeCrct(vo);
	}

	/**
	 * 약관동의 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception {
		mbTermsAgreeCrctMapper.removeMbTermsAgreeCrct(vo);
	}

	/**
	 * 약관동의 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return 조회한 약관동의 정정
	 * @exception Exception
	 */
	@Override
	public MbTermsAgreeCrctVO retrieveMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception {
		MbTermsAgreeCrctVO resultVO = mbTermsAgreeCrctMapper.retrieveMbTermsAgreeCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 약관동의 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbTermsAgreeCrctList(CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeCrctMapper.retrieveMbTermsAgreeCrctList(searchVO);
	}

	/**
	 * 약관동의 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbTermsAgreeCrctListCnt(CmmDefaultVO searchVO) {
		return mbTermsAgreeCrctMapper.retrieveMbTermsAgreeCrctListCnt(searchVO);
	}

}
