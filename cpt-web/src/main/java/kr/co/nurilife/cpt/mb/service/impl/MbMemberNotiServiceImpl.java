package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbMemberNotiService;
import kr.co.nurilife.cpt.mb.service.MbMemberNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbMemberNotiServiceImpl.java
 * @Description : 포털회원 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     최동욱         최초생성
 * @ 2019.08.20     박지영         CSR-2019-0494 조회조건 추가
 * @ 2021.01.25     최동욱         CSR-2021-0311 정렬순서 변경
 * @ 2022.01.15     오지은         CSR-2022-0465 페이징 오류 수정
 * @ 2022.12.06     강민호         CSR-2022-0854 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbMemberNotiService")
public class MbMemberNotiServiceImpl extends EgovAbstractServiceImpl implements MbMemberNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberNotiServiceImpl.class);

	/** MbMemberNotiMapper */
	@Resource(name = "mbMemberNotiMapper")
	private MbMemberNotiMapper mbMemberNotiMapper;

	/**
	 * 포털회원 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbMemberNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbMemberNoti(MbMemberNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbMemberNotiMapper.registMbMemberNoti(vo);
		return vo.getMemberNo();
	}

	/**
	 * 포털회원 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbMemberNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbMemberNoti(MbMemberNotiVO vo) throws Exception {
		mbMemberNotiMapper.modifyMbMemberNoti(vo);
	}

	/**
	 * 포털회원 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbMemberNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbMemberNoti(MbMemberNotiVO vo) throws Exception {
		mbMemberNotiMapper.removeMbMemberNoti(vo);
	}

	/**
	 * 포털회원 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberNotiVO
	 * @return 조회한 포털회원 통지
	 * @exception Exception
	 */
	@Override
	public MbMemberNotiVO retrieveMbMemberNoti(MbMemberNotiVO vo) throws Exception {
		MbMemberNotiVO resultVO = mbMemberNotiMapper.retrieveMbMemberNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 포털회원 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbMemberNotiList(CmmDefaultVO searchVO) throws Exception {
		return mbMemberNotiMapper.retrieveMbMemberNotiList(searchVO);
	}

	/**
	 * 포털회원 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbMemberNotiListCnt(CmmDefaultVO searchVO) {
		return mbMemberNotiMapper.retrieveMbMemberNotiListCnt(searchVO);
	}

}
