package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpRegulatoryHistService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpRegulatoryHistServiceImpl.java
 * @Description : 감독보고 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     신미경         최초생성
 * @ 2021.08.12     권혁진         CSR-2021-0743 운영 오류 수정
 * @ 2023.03.03     권혁진         CSR-2023-0820 운영 오류 수정
 * @ 2024.06.01     이정민         CSR-2024-0713 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpRegulatoryHistService")
public class RpRegulatoryHistServiceImpl extends EgovAbstractServiceImpl implements RpRegulatoryHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryHistServiceImpl.class);

	/** RpRegulatoryHistMapper */
	@Resource(name = "rpRegulatoryHistMapper")
	private RpRegulatoryHistMapper rpRegulatoryHistMapper;

	/**
	 * 감독보고 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpRegulatoryHistMapper.registRpRegulatoryHist(vo);
		return vo.getRegReportNo();
	}

	/**
	 * 감독보고 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception {
		rpRegulatoryHistMapper.modifyRpRegulatoryHist(vo);
	}

	/**
	 * 감독보고 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception {
		rpRegulatoryHistMapper.removeRpRegulatoryHist(vo);
	}

	/**
	 * 감독보고 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryHistVO
	 * @return 조회한 감독보고 변경이력
	 * @exception Exception
	 */
	@Override
	public RpRegulatoryHistVO retrieveRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception {
		RpRegulatoryHistVO resultVO = rpRegulatoryHistMapper.retrieveRpRegulatoryHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 감독보고 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpRegulatoryHistList(CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryHistMapper.retrieveRpRegulatoryHistList(searchVO);
	}

	/**
	 * 감독보고 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpRegulatoryHistListCnt(CmmDefaultVO searchVO) {
		return rpRegulatoryHistMapper.retrieveRpRegulatoryHistListCnt(searchVO);
	}

}
