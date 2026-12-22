package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbMemberHistService;
import kr.co.nurilife.cpt.mb.service.MbMemberHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbMemberHistServiceImpl.java
 * @Description : 포털회원 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     이정민         최초생성
 * @ 2022.05.07     박지영         CSR-2022-0308 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbMemberHistService")
public class MbMemberHistServiceImpl extends EgovAbstractServiceImpl implements MbMemberHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberHistServiceImpl.class);

	/** MbMemberHistMapper */
	@Resource(name = "mbMemberHistMapper")
	private MbMemberHistMapper mbMemberHistMapper;

	/**
	 * 포털회원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbMemberHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbMemberHist(MbMemberHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbMemberHistMapper.registMbMemberHist(vo);
		return vo.getMemberNo();
	}

	/**
	 * 포털회원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbMemberHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbMemberHist(MbMemberHistVO vo) throws Exception {
		mbMemberHistMapper.modifyMbMemberHist(vo);
	}

	/**
	 * 포털회원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbMemberHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbMemberHist(MbMemberHistVO vo) throws Exception {
		mbMemberHistMapper.removeMbMemberHist(vo);
	}

	/**
	 * 포털회원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberHistVO
	 * @return 조회한 포털회원 변경이력
	 * @exception Exception
	 */
	@Override
	public MbMemberHistVO retrieveMbMemberHist(MbMemberHistVO vo) throws Exception {
		MbMemberHistVO resultVO = mbMemberHistMapper.retrieveMbMemberHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 포털회원 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbMemberHistList(CmmDefaultVO searchVO) throws Exception {
		return mbMemberHistMapper.retrieveMbMemberHistList(searchVO);
	}

	/**
	 * 포털회원 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbMemberHistListCnt(CmmDefaultVO searchVO) {
		return mbMemberHistMapper.retrieveMbMemberHistListCnt(searchVO);
	}

}
