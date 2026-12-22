package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyCertIssueAtchService;
import kr.co.nurilife.cpt.my.service.MyCertIssueAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyCertIssueAtchServiceImpl.java
 * @Description : 증명서발급 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     정수진         최초생성
 * @ 2020.01.12     조은비         CSR-2020-0464 예외처리 보완
 * @ 2023.11.12     조은비         CSR-2023-0189 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myCertIssueAtchService")
public class MyCertIssueAtchServiceImpl extends EgovAbstractServiceImpl implements MyCertIssueAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueAtchServiceImpl.class);

	/** MyCertIssueAtchMapper */
	@Resource(name = "myCertIssueAtchMapper")
	private MyCertIssueAtchMapper myCertIssueAtchMapper;

	/**
	 * 증명서발급 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myCertIssueAtchMapper.registMyCertIssueAtch(vo);
		return vo.getCertNo();
	}

	/**
	 * 증명서발급 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception {
		myCertIssueAtchMapper.modifyMyCertIssueAtch(vo);
	}

	/**
	 * 증명서발급 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception {
		myCertIssueAtchMapper.removeMyCertIssueAtch(vo);
	}

	/**
	 * 증명서발급 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueAtchVO
	 * @return 조회한 증명서발급 첨부
	 * @exception Exception
	 */
	@Override
	public MyCertIssueAtchVO retrieveMyCertIssueAtch(MyCertIssueAtchVO vo) throws Exception {
		MyCertIssueAtchVO resultVO = myCertIssueAtchMapper.retrieveMyCertIssueAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 증명서발급 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyCertIssueAtchList(CmmDefaultVO searchVO) throws Exception {
		return myCertIssueAtchMapper.retrieveMyCertIssueAtchList(searchVO);
	}

	/**
	 * 증명서발급 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyCertIssueAtchListCnt(CmmDefaultVO searchVO) {
		return myCertIssueAtchMapper.retrieveMyCertIssueAtchListCnt(searchVO);
	}

}
