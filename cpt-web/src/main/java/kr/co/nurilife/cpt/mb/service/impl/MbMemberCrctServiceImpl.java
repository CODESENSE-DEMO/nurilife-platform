package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbMemberCrctService;
import kr.co.nurilife.cpt.mb.service.MbMemberCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbMemberCrctServiceImpl.java
 * @Description : 포털회원 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     신미경         최초생성
 * @ 2019.08.27     정수진         CSR-2019-0878 화면 항목 변경
 * @ 2020.12.20     오지은         CSR-2020-0520 페이징 오류 수정
 * @ 2021.07.01     최동욱         CSR-2021-0154 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbMemberCrctService")
public class MbMemberCrctServiceImpl extends EgovAbstractServiceImpl implements MbMemberCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberCrctServiceImpl.class);

	/** MbMemberCrctMapper */
	@Resource(name = "mbMemberCrctMapper")
	private MbMemberCrctMapper mbMemberCrctMapper;

	/**
	 * 포털회원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbMemberCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbMemberCrct(MbMemberCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbMemberCrctMapper.registMbMemberCrct(vo);
		return vo.getMemberNo();
	}

	/**
	 * 포털회원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbMemberCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbMemberCrct(MbMemberCrctVO vo) throws Exception {
		mbMemberCrctMapper.modifyMbMemberCrct(vo);
	}

	/**
	 * 포털회원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbMemberCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbMemberCrct(MbMemberCrctVO vo) throws Exception {
		mbMemberCrctMapper.removeMbMemberCrct(vo);
	}

	/**
	 * 포털회원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberCrctVO
	 * @return 조회한 포털회원 정정
	 * @exception Exception
	 */
	@Override
	public MbMemberCrctVO retrieveMbMemberCrct(MbMemberCrctVO vo) throws Exception {
		MbMemberCrctVO resultVO = mbMemberCrctMapper.retrieveMbMemberCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 포털회원 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbMemberCrctList(CmmDefaultVO searchVO) throws Exception {
		return mbMemberCrctMapper.retrieveMbMemberCrctList(searchVO);
	}

	/**
	 * 포털회원 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbMemberCrctListCnt(CmmDefaultVO searchVO) {
		return mbMemberCrctMapper.retrieveMbMemberCrctListCnt(searchVO);
	}

}
