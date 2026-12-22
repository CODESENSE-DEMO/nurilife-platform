package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcCustNoteHistService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcCustNoteHistServiceImpl.java
 * @Description : 고객메모 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     김성훈         최초생성
 * @ 2021.02.16     오지은         CSR-2021-0878 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acCustNoteHistService")
public class AcCustNoteHistServiceImpl extends EgovAbstractServiceImpl implements AcCustNoteHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteHistServiceImpl.class);

	/** AcCustNoteHistMapper */
	@Resource(name = "acCustNoteHistMapper")
	private AcCustNoteHistMapper acCustNoteHistMapper;

	/**
	 * 고객메모 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcCustNoteHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcCustNoteHist(AcCustNoteHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acCustNoteHistMapper.registAcCustNoteHist(vo);
		return vo.getNoteNo();
	}

	/**
	 * 고객메모 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcCustNoteHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcCustNoteHist(AcCustNoteHistVO vo) throws Exception {
		acCustNoteHistMapper.modifyAcCustNoteHist(vo);
	}

	/**
	 * 고객메모 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcCustNoteHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcCustNoteHist(AcCustNoteHistVO vo) throws Exception {
		acCustNoteHistMapper.removeAcCustNoteHist(vo);
	}

	/**
	 * 고객메모 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteHistVO
	 * @return 조회한 고객메모 변경이력
	 * @exception Exception
	 */
	@Override
	public AcCustNoteHistVO retrieveAcCustNoteHist(AcCustNoteHistVO vo) throws Exception {
		AcCustNoteHistVO resultVO = acCustNoteHistMapper.retrieveAcCustNoteHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객메모 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcCustNoteHistList(CmmDefaultVO searchVO) throws Exception {
		return acCustNoteHistMapper.retrieveAcCustNoteHistList(searchVO);
	}

	/**
	 * 고객메모 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcCustNoteHistListCnt(CmmDefaultVO searchVO) {
		return acCustNoteHistMapper.retrieveAcCustNoteHistListCnt(searchVO);
	}

}
