package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcCustNoteAtchService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcCustNoteAtchServiceImpl.java
 * @Description : 고객메모 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     윤태식         최초생성
 * @ 2017.04.21     강민호         CSR-2017-0448 페이징 오류 수정
 * @ 2017.05.09     강민호         CSR-2017-0134 개인정보 마스킹 적용
 * @ 2022.10.20     강민호         CSR-2022-0603 성능 개선(인덱스 힌트 추가)
 * @ 2024.08.02     강민호         CSR-2024-0752 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acCustNoteAtchService")
public class AcCustNoteAtchServiceImpl extends EgovAbstractServiceImpl implements AcCustNoteAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteAtchServiceImpl.class);

	/** AcCustNoteAtchMapper */
	@Resource(name = "acCustNoteAtchMapper")
	private AcCustNoteAtchMapper acCustNoteAtchMapper;

	/**
	 * 고객메모 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcCustNoteAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acCustNoteAtchMapper.registAcCustNoteAtch(vo);
		return vo.getNoteNo();
	}

	/**
	 * 고객메모 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcCustNoteAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception {
		acCustNoteAtchMapper.modifyAcCustNoteAtch(vo);
	}

	/**
	 * 고객메모 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcCustNoteAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception {
		acCustNoteAtchMapper.removeAcCustNoteAtch(vo);
	}

	/**
	 * 고객메모 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteAtchVO
	 * @return 조회한 고객메모 첨부
	 * @exception Exception
	 */
	@Override
	public AcCustNoteAtchVO retrieveAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception {
		AcCustNoteAtchVO resultVO = acCustNoteAtchMapper.retrieveAcCustNoteAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객메모 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcCustNoteAtchList(CmmDefaultVO searchVO) throws Exception {
		return acCustNoteAtchMapper.retrieveAcCustNoteAtchList(searchVO);
	}

	/**
	 * 고객메모 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcCustNoteAtchListCnt(CmmDefaultVO searchVO) {
		return acCustNoteAtchMapper.retrieveAcCustNoteAtchListCnt(searchVO);
	}

}
