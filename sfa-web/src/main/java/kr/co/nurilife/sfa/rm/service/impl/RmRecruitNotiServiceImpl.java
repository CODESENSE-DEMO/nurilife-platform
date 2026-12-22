package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmRecruitNotiService;
import kr.co.nurilife.sfa.rm.service.RmRecruitNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmRecruitNotiServiceImpl.java
 * @Description : 위촉 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     서준호         최초생성
 * @ 2021.10.22     오지은         CSR-2021-0365 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmRecruitNotiService")
public class RmRecruitNotiServiceImpl extends EgovAbstractServiceImpl implements RmRecruitNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitNotiServiceImpl.class);

	/** RmRecruitNotiMapper */
	@Resource(name = "rmRecruitNotiMapper")
	private RmRecruitNotiMapper rmRecruitNotiMapper;

	/**
	 * 위촉 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmRecruitNoti(RmRecruitNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmRecruitNotiMapper.registRmRecruitNoti(vo);
		return vo.getRecruitNo();
	}

	/**
	 * 위촉 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmRecruitNoti(RmRecruitNotiVO vo) throws Exception {
		rmRecruitNotiMapper.modifyRmRecruitNoti(vo);
	}

	/**
	 * 위촉 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmRecruitNoti(RmRecruitNotiVO vo) throws Exception {
		rmRecruitNotiMapper.removeRmRecruitNoti(vo);
	}

	/**
	 * 위촉 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitNotiVO
	 * @return 조회한 위촉 통지
	 * @exception Exception
	 */
	@Override
	public RmRecruitNotiVO retrieveRmRecruitNoti(RmRecruitNotiVO vo) throws Exception {
		RmRecruitNotiVO resultVO = rmRecruitNotiMapper.retrieveRmRecruitNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 위촉 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmRecruitNotiList(CmmDefaultVO searchVO) throws Exception {
		return rmRecruitNotiMapper.retrieveRmRecruitNotiList(searchVO);
	}

	/**
	 * 위촉 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmRecruitNotiListCnt(CmmDefaultVO searchVO) {
		return rmRecruitNotiMapper.retrieveRmRecruitNotiListCnt(searchVO);
	}

}
