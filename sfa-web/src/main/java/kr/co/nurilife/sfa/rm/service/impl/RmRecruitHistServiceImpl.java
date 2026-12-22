package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmRecruitHistService;
import kr.co.nurilife.sfa.rm.service.RmRecruitHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmRecruitHistServiceImpl.java
 * @Description : 위촉 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     정수진         최초생성
 * @ 2021.05.06     장혜린         CSR-2021-0784 정렬순서 변경
 * @ 2023.07.19     권혁진         CSR-2023-0639 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmRecruitHistService")
public class RmRecruitHistServiceImpl extends EgovAbstractServiceImpl implements RmRecruitHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitHistServiceImpl.class);

	/** RmRecruitHistMapper */
	@Resource(name = "rmRecruitHistMapper")
	private RmRecruitHistMapper rmRecruitHistMapper;

	/**
	 * 위촉 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmRecruitHist(RmRecruitHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmRecruitHistMapper.registRmRecruitHist(vo);
		return vo.getRecruitNo();
	}

	/**
	 * 위촉 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmRecruitHist(RmRecruitHistVO vo) throws Exception {
		rmRecruitHistMapper.modifyRmRecruitHist(vo);
	}

	/**
	 * 위촉 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmRecruitHist(RmRecruitHistVO vo) throws Exception {
		rmRecruitHistMapper.removeRmRecruitHist(vo);
	}

	/**
	 * 위촉 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitHistVO
	 * @return 조회한 위촉 변경이력
	 * @exception Exception
	 */
	@Override
	public RmRecruitHistVO retrieveRmRecruitHist(RmRecruitHistVO vo) throws Exception {
		RmRecruitHistVO resultVO = rmRecruitHistMapper.retrieveRmRecruitHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 위촉 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmRecruitHistList(CmmDefaultVO searchVO) throws Exception {
		return rmRecruitHistMapper.retrieveRmRecruitHistList(searchVO);
	}

	/**
	 * 위촉 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmRecruitHistListCnt(CmmDefaultVO searchVO) {
		return rmRecruitHistMapper.retrieveRmRecruitHistListCnt(searchVO);
	}

}
