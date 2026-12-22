package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcCustNoteNotiService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcCustNoteNotiServiceImpl.java
 * @Description : 고객메모 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     조은비         최초생성
 * @ 2018.01.28     강민호         CSR-2018-0469 금감원 지적사항 반영
 * @ 2022.02.16     오지은         CSR-2022-0433 컬럼 추가에 따른 수정
 * @ 2024.09.21     임재현         CSR-2024-0827 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acCustNoteNotiService")
public class AcCustNoteNotiServiceImpl extends EgovAbstractServiceImpl implements AcCustNoteNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteNotiServiceImpl.class);

	/** AcCustNoteNotiMapper */
	@Resource(name = "acCustNoteNotiMapper")
	private AcCustNoteNotiMapper acCustNoteNotiMapper;

	/**
	 * 고객메모 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcCustNoteNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acCustNoteNotiMapper.registAcCustNoteNoti(vo);
		return vo.getNoteNo();
	}

	/**
	 * 고객메모 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcCustNoteNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception {
		acCustNoteNotiMapper.modifyAcCustNoteNoti(vo);
	}

	/**
	 * 고객메모 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcCustNoteNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception {
		acCustNoteNotiMapper.removeAcCustNoteNoti(vo);
	}

	/**
	 * 고객메모 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteNotiVO
	 * @return 조회한 고객메모 통지
	 * @exception Exception
	 */
	@Override
	public AcCustNoteNotiVO retrieveAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception {
		AcCustNoteNotiVO resultVO = acCustNoteNotiMapper.retrieveAcCustNoteNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객메모 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcCustNoteNotiList(CmmDefaultVO searchVO) throws Exception {
		return acCustNoteNotiMapper.retrieveAcCustNoteNotiList(searchVO);
	}

	/**
	 * 고객메모 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcCustNoteNotiListCnt(CmmDefaultVO searchVO) {
		return acCustNoteNotiMapper.retrieveAcCustNoteNotiListCnt(searchVO);
	}

}
