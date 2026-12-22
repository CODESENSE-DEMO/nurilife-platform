package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpRegulatoryAprvService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpRegulatoryAprvServiceImpl.java
 * @Description : 감독보고 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     김성훈         최초생성
 * @ 2022.09.23     윤태식         CSR-2022-0392 권한 체크 추가
 * @ 2024.03.11     최동욱         CSR-2024-0234 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpRegulatoryAprvService")
public class RpRegulatoryAprvServiceImpl extends EgovAbstractServiceImpl implements RpRegulatoryAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryAprvServiceImpl.class);

	/** RpRegulatoryAprvMapper */
	@Resource(name = "rpRegulatoryAprvMapper")
	private RpRegulatoryAprvMapper rpRegulatoryAprvMapper;

	/**
	 * 감독보고 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpRegulatoryAprvMapper.registRpRegulatoryAprv(vo);
		return vo.getRegReportNo();
	}

	/**
	 * 감독보고 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception {
		rpRegulatoryAprvMapper.modifyRpRegulatoryAprv(vo);
	}

	/**
	 * 감독보고 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception {
		rpRegulatoryAprvMapper.removeRpRegulatoryAprv(vo);
	}

	/**
	 * 감독보고 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryAprvVO
	 * @return 조회한 감독보고 결재
	 * @exception Exception
	 */
	@Override
	public RpRegulatoryAprvVO retrieveRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception {
		RpRegulatoryAprvVO resultVO = rpRegulatoryAprvMapper.retrieveRpRegulatoryAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 감독보고 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpRegulatoryAprvList(CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryAprvMapper.retrieveRpRegulatoryAprvList(searchVO);
	}

	/**
	 * 감독보고 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpRegulatoryAprvListCnt(CmmDefaultVO searchVO) {
		return rpRegulatoryAprvMapper.retrieveRpRegulatoryAprvListCnt(searchVO);
	}

}
