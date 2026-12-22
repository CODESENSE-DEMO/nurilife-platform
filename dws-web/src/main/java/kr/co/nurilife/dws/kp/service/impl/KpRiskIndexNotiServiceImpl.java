package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpRiskIndexNotiService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpRiskIndexNotiServiceImpl.java
 * @Description : 리스크지표 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     김성훈         최초생성
 * @ 2019.07.12     김성훈         CSR-2019-0549 예외처리 보완
 * @ 2024.12.03     박지영         CSR-2024-0530 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpRiskIndexNotiService")
public class KpRiskIndexNotiServiceImpl extends EgovAbstractServiceImpl implements KpRiskIndexNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexNotiServiceImpl.class);

	/** KpRiskIndexNotiMapper */
	@Resource(name = "kpRiskIndexNotiMapper")
	private KpRiskIndexNotiMapper kpRiskIndexNotiMapper;

	/**
	 * 리스크지표 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpRiskIndexNotiMapper.registKpRiskIndexNoti(vo);
		return vo.getRiskNo();
	}

	/**
	 * 리스크지표 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception {
		kpRiskIndexNotiMapper.modifyKpRiskIndexNoti(vo);
	}

	/**
	 * 리스크지표 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception {
		kpRiskIndexNotiMapper.removeKpRiskIndexNoti(vo);
	}

	/**
	 * 리스크지표 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexNotiVO
	 * @return 조회한 리스크지표 통지
	 * @exception Exception
	 */
	@Override
	public KpRiskIndexNotiVO retrieveKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception {
		KpRiskIndexNotiVO resultVO = kpRiskIndexNotiMapper.retrieveKpRiskIndexNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 리스크지표 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpRiskIndexNotiList(CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexNotiMapper.retrieveKpRiskIndexNotiList(searchVO);
	}

	/**
	 * 리스크지표 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpRiskIndexNotiListCnt(CmmDefaultVO searchVO) {
		return kpRiskIndexNotiMapper.retrieveKpRiskIndexNotiListCnt(searchVO);
	}

}
