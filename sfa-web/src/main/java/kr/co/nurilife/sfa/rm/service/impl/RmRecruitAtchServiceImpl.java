package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmRecruitAtchService;
import kr.co.nurilife.sfa.rm.service.RmRecruitAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmRecruitAtchServiceImpl.java
 * @Description : 위촉 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     한승우         최초생성
 * @ 2019.05.13     신미경         CSR-2019-0632 불필요 로그 정리
 * @ 2019.09.01     임재현         CSR-2019-0219 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmRecruitAtchService")
public class RmRecruitAtchServiceImpl extends EgovAbstractServiceImpl implements RmRecruitAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitAtchServiceImpl.class);

	/** RmRecruitAtchMapper */
	@Resource(name = "rmRecruitAtchMapper")
	private RmRecruitAtchMapper rmRecruitAtchMapper;

	/**
	 * 위촉 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmRecruitAtch(RmRecruitAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmRecruitAtchMapper.registRmRecruitAtch(vo);
		return vo.getRecruitNo();
	}

	/**
	 * 위촉 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmRecruitAtch(RmRecruitAtchVO vo) throws Exception {
		rmRecruitAtchMapper.modifyRmRecruitAtch(vo);
	}

	/**
	 * 위촉 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmRecruitAtch(RmRecruitAtchVO vo) throws Exception {
		rmRecruitAtchMapper.removeRmRecruitAtch(vo);
	}

	/**
	 * 위촉 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitAtchVO
	 * @return 조회한 위촉 첨부
	 * @exception Exception
	 */
	@Override
	public RmRecruitAtchVO retrieveRmRecruitAtch(RmRecruitAtchVO vo) throws Exception {
		RmRecruitAtchVO resultVO = rmRecruitAtchMapper.retrieveRmRecruitAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 위촉 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmRecruitAtchList(CmmDefaultVO searchVO) throws Exception {
		return rmRecruitAtchMapper.retrieveRmRecruitAtchList(searchVO);
	}

	/**
	 * 위촉 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmRecruitAtchListCnt(CmmDefaultVO searchVO) {
		return rmRecruitAtchMapper.retrieveRmRecruitAtchListCnt(searchVO);
	}

}
