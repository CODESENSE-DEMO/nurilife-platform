package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpRegulatoryReconService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpRegulatoryReconServiceImpl.java
 * @Description : 감독보고 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     박지영         최초생성
 * @ 2019.06.05     오지은         CSR-2019-0314 금감원 지적사항 반영
 * @ 2020.03.03     황보람         CSR-2020-0429 권한 체크 추가
 * @ 2021.03.12     권혁진         CSR-2021-0011 신규 상품 대응
 * @ 2022.04.21     권혁진         CSR-2022-0850 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpRegulatoryReconService")
public class RpRegulatoryReconServiceImpl extends EgovAbstractServiceImpl implements RpRegulatoryReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryReconServiceImpl.class);

	/** RpRegulatoryReconMapper */
	@Resource(name = "rpRegulatoryReconMapper")
	private RpRegulatoryReconMapper rpRegulatoryReconMapper;

	/**
	 * 감독보고 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpRegulatoryReconMapper.registRpRegulatoryRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 감독보고 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception {
		rpRegulatoryReconMapper.modifyRpRegulatoryRecon(vo);
	}

	/**
	 * 감독보고 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception {
		rpRegulatoryReconMapper.removeRpRegulatoryRecon(vo);
	}

	/**
	 * 감독보고 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryReconVO
	 * @return 조회한 감독보고 대사
	 * @exception Exception
	 */
	@Override
	public RpRegulatoryReconVO retrieveRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception {
		RpRegulatoryReconVO resultVO = rpRegulatoryReconMapper.retrieveRpRegulatoryRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 감독보고 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpRegulatoryReconList(CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryReconMapper.retrieveRpRegulatoryReconList(searchVO);
	}

	/**
	 * 감독보고 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpRegulatoryReconListCnt(CmmDefaultVO searchVO) {
		return rpRegulatoryReconMapper.retrieveRpRegulatoryReconListCnt(searchVO);
	}

}
