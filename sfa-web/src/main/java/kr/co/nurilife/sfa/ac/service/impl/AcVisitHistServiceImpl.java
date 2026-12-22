package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcVisitHistService;
import kr.co.nurilife.sfa.ac.service.AcVisitHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcVisitHistServiceImpl.java
 * @Description : 방문활동 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     권혁진         최초생성
 * @ 2018.12.09     윤태식         CSR-2018-0864 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acVisitHistService")
public class AcVisitHistServiceImpl extends EgovAbstractServiceImpl implements AcVisitHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitHistServiceImpl.class);

	/** AcVisitHistMapper */
	@Resource(name = "acVisitHistMapper")
	private AcVisitHistMapper acVisitHistMapper;

	/**
	 * 방문활동 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcVisitHist(AcVisitHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acVisitHistMapper.registAcVisitHist(vo);
		return vo.getVisitNo();
	}

	/**
	 * 방문활동 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcVisitHist(AcVisitHistVO vo) throws Exception {
		acVisitHistMapper.modifyAcVisitHist(vo);
	}

	/**
	 * 방문활동 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcVisitHist(AcVisitHistVO vo) throws Exception {
		acVisitHistMapper.removeAcVisitHist(vo);
	}

	/**
	 * 방문활동 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitHistVO
	 * @return 조회한 방문활동 변경이력
	 * @exception Exception
	 */
	@Override
	public AcVisitHistVO retrieveAcVisitHist(AcVisitHistVO vo) throws Exception {
		AcVisitHistVO resultVO = acVisitHistMapper.retrieveAcVisitHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 방문활동 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcVisitHistList(CmmDefaultVO searchVO) throws Exception {
		return acVisitHistMapper.retrieveAcVisitHistList(searchVO);
	}

	/**
	 * 방문활동 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcVisitHistListCnt(CmmDefaultVO searchVO) {
		return acVisitHistMapper.retrieveAcVisitHistListCnt(searchVO);
	}

}
