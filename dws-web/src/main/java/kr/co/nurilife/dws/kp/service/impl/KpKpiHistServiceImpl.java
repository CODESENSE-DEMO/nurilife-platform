package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpKpiHistService;
import kr.co.nurilife.dws.kp.service.KpKpiHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpKpiHistServiceImpl.java
 * @Description : 핵심지표 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     강민호         최초생성
 * @ 2019.06.07     권혁진         CSR-2019-0422 화면 항목 변경
 * @ 2022.07.25     신미경         CSR-2022-0413 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.17     장혜린         CSR-2023-0886 금감원 지적사항 반영
 * @ 2024.10.09     황보람         CSR-2024-0319 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpKpiHistService")
public class KpKpiHistServiceImpl extends EgovAbstractServiceImpl implements KpKpiHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiHistServiceImpl.class);

	/** KpKpiHistMapper */
	@Resource(name = "kpKpiHistMapper")
	private KpKpiHistMapper kpKpiHistMapper;

	/**
	 * 핵심지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpKpiHist(KpKpiHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpKpiHistMapper.registKpKpiHist(vo);
		return vo.getKpiNo();
	}

	/**
	 * 핵심지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpKpiHist(KpKpiHistVO vo) throws Exception {
		kpKpiHistMapper.modifyKpKpiHist(vo);
	}

	/**
	 * 핵심지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpKpiHist(KpKpiHistVO vo) throws Exception {
		kpKpiHistMapper.removeKpKpiHist(vo);
	}

	/**
	 * 핵심지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiHistVO
	 * @return 조회한 핵심지표 변경이력
	 * @exception Exception
	 */
	@Override
	public KpKpiHistVO retrieveKpKpiHist(KpKpiHistVO vo) throws Exception {
		KpKpiHistVO resultVO = kpKpiHistMapper.retrieveKpKpiHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 핵심지표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpKpiHistList(CmmDefaultVO searchVO) throws Exception {
		return kpKpiHistMapper.retrieveKpKpiHistList(searchVO);
	}

	/**
	 * 핵심지표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpKpiHistListCnt(CmmDefaultVO searchVO) {
		return kpKpiHistMapper.retrieveKpKpiHistListCnt(searchVO);
	}

}
