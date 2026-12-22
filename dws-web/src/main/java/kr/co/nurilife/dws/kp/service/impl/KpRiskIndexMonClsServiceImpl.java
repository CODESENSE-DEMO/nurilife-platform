package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpRiskIndexMonClsService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpRiskIndexMonClsServiceImpl.java
 * @Description : 리스크지표 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     권혁진         최초생성
 * @ 2018.04.20     강민호         CSR-2018-0631 조회조건 추가
 * @ 2019.05.02     윤태식         CSR-2019-0763 페이징 오류 수정
 * @ 2020.02.08     이정민         CSR-2020-0097 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpRiskIndexMonClsService")
public class KpRiskIndexMonClsServiceImpl extends EgovAbstractServiceImpl implements KpRiskIndexMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexMonClsServiceImpl.class);

	/** KpRiskIndexMonClsMapper */
	@Resource(name = "kpRiskIndexMonClsMapper")
	private KpRiskIndexMonClsMapper kpRiskIndexMonClsMapper;

	/**
	 * 리스크지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpRiskIndexMonClsMapper.registKpRiskIndexMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 리스크지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception {
		kpRiskIndexMonClsMapper.modifyKpRiskIndexMonCls(vo);
	}

	/**
	 * 리스크지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception {
		kpRiskIndexMonClsMapper.removeKpRiskIndexMonCls(vo);
	}

	/**
	 * 리스크지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return 조회한 리스크지표 월마감
	 * @exception Exception
	 */
	@Override
	public KpRiskIndexMonClsVO retrieveKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception {
		KpRiskIndexMonClsVO resultVO = kpRiskIndexMonClsMapper.retrieveKpRiskIndexMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 리스크지표 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpRiskIndexMonClsList(CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexMonClsMapper.retrieveKpRiskIndexMonClsList(searchVO);
	}

	/**
	 * 리스크지표 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpRiskIndexMonClsListCnt(CmmDefaultVO searchVO) {
		return kpRiskIndexMonClsMapper.retrieveKpRiskIndexMonClsListCnt(searchVO);
	}

}
