package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdEnrollHistService;
import kr.co.nurilife.sfa.ed.service.EdEnrollHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : EdEnrollHistServiceImpl.java
 * @Description : 수강신청 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     임재현         최초생성
 * @ 2019.05.13     윤태식         CSR-2019-0240 권한 체크 추가
 * @ 2024.05.13     신미경         CSR-2024-0340 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edEnrollHistService")
public class EdEnrollHistServiceImpl extends EgovAbstractServiceImpl implements EdEnrollHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollHistServiceImpl.class);

	/** EdEnrollHistMapper */
	@Resource(name = "edEnrollHistMapper")
	private EdEnrollHistMapper edEnrollHistMapper;

	/**
	 * 수강신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdEnrollHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdEnrollHist(EdEnrollHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		edEnrollHistMapper.registEdEnrollHist(vo);
		return vo.getEnrollNo();
	}

	/**
	 * 수강신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdEnrollHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdEnrollHist(EdEnrollHistVO vo) throws Exception {
		edEnrollHistMapper.modifyEdEnrollHist(vo);
	}

	/**
	 * 수강신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdEnrollHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdEnrollHist(EdEnrollHistVO vo) throws Exception {
		edEnrollHistMapper.removeEdEnrollHist(vo);
	}

	/**
	 * 수강신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollHistVO
	 * @return 조회한 수강신청 변경이력
	 * @exception Exception
	 */
	@Override
	public EdEnrollHistVO retrieveEdEnrollHist(EdEnrollHistVO vo) throws Exception {
		EdEnrollHistVO resultVO = edEnrollHistMapper.retrieveEdEnrollHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수강신청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdEnrollHistList(CmmDefaultVO searchVO) throws Exception {
		return edEnrollHistMapper.retrieveEdEnrollHistList(searchVO);
	}

	/**
	 * 수강신청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdEnrollHistListCnt(CmmDefaultVO searchVO) {
		return edEnrollHistMapper.retrieveEdEnrollHistListCnt(searchVO);
	}

}
