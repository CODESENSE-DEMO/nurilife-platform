package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmRecruitAprvService;
import kr.co.nurilife.sfa.rm.service.RmRecruitAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmRecruitAprvServiceImpl.java
 * @Description : 위촉 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     최동욱         최초생성
 * @ 2020.11.06     서준호         CSR-2020-0657 컬럼 추가에 따른 수정
 * @ 2022.04.25     조은비         CSR-2022-0794 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmRecruitAprvService")
public class RmRecruitAprvServiceImpl extends EgovAbstractServiceImpl implements RmRecruitAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitAprvServiceImpl.class);

	/** RmRecruitAprvMapper */
	@Resource(name = "rmRecruitAprvMapper")
	private RmRecruitAprvMapper rmRecruitAprvMapper;

	/**
	 * 위촉 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmRecruitAprv(RmRecruitAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmRecruitAprvMapper.registRmRecruitAprv(vo);
		return vo.getRecruitNo();
	}

	/**
	 * 위촉 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmRecruitAprv(RmRecruitAprvVO vo) throws Exception {
		rmRecruitAprvMapper.modifyRmRecruitAprv(vo);
	}

	/**
	 * 위촉 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmRecruitAprv(RmRecruitAprvVO vo) throws Exception {
		rmRecruitAprvMapper.removeRmRecruitAprv(vo);
	}

	/**
	 * 위촉 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitAprvVO
	 * @return 조회한 위촉 결재
	 * @exception Exception
	 */
	@Override
	public RmRecruitAprvVO retrieveRmRecruitAprv(RmRecruitAprvVO vo) throws Exception {
		RmRecruitAprvVO resultVO = rmRecruitAprvMapper.retrieveRmRecruitAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 위촉 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmRecruitAprvList(CmmDefaultVO searchVO) throws Exception {
		return rmRecruitAprvMapper.retrieveRmRecruitAprvList(searchVO);
	}

	/**
	 * 위촉 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmRecruitAprvListCnt(CmmDefaultVO searchVO) {
		return rmRecruitAprvMapper.retrieveRmRecruitAprvListCnt(searchVO);
	}

}
