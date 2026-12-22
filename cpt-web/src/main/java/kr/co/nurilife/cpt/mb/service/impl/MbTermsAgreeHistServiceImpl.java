package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeHistService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbTermsAgreeHistServiceImpl.java
 * @Description : 약관동의 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     임재현         최초생성
 * @ 2021.01.14     강민호         CSR-2021-0759 화면 항목 변경
 * @ 2024.02.17     최동욱         CSR-2024-0089 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbTermsAgreeHistService")
public class MbTermsAgreeHistServiceImpl extends EgovAbstractServiceImpl implements MbTermsAgreeHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeHistServiceImpl.class);

	/** MbTermsAgreeHistMapper */
	@Resource(name = "mbTermsAgreeHistMapper")
	private MbTermsAgreeHistMapper mbTermsAgreeHistMapper;

	/**
	 * 약관동의 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbTermsAgreeHistMapper.registMbTermsAgreeHist(vo);
		return vo.getAgreeNo();
	}

	/**
	 * 약관동의 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception {
		mbTermsAgreeHistMapper.modifyMbTermsAgreeHist(vo);
	}

	/**
	 * 약관동의 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception {
		mbTermsAgreeHistMapper.removeMbTermsAgreeHist(vo);
	}

	/**
	 * 약관동의 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeHistVO
	 * @return 조회한 약관동의 변경이력
	 * @exception Exception
	 */
	@Override
	public MbTermsAgreeHistVO retrieveMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception {
		MbTermsAgreeHistVO resultVO = mbTermsAgreeHistMapper.retrieveMbTermsAgreeHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 약관동의 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbTermsAgreeHistList(CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeHistMapper.retrieveMbTermsAgreeHistList(searchVO);
	}

	/**
	 * 약관동의 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbTermsAgreeHistListCnt(CmmDefaultVO searchVO) {
		return mbTermsAgreeHistMapper.retrieveMbTermsAgreeHistListCnt(searchVO);
	}

}
