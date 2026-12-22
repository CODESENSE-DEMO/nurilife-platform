package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyCertIssueHistService;
import kr.co.nurilife.cpt.my.service.MyCertIssueHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyCertIssueHistServiceImpl.java
 * @Description : 증명서발급 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     강민호         최초생성
 * @ 2019.06.09     윤태식         CSR-2019-0104 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myCertIssueHistService")
public class MyCertIssueHistServiceImpl extends EgovAbstractServiceImpl implements MyCertIssueHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueHistServiceImpl.class);

	/** MyCertIssueHistMapper */
	@Resource(name = "myCertIssueHistMapper")
	private MyCertIssueHistMapper myCertIssueHistMapper;

	/**
	 * 증명서발급 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyCertIssueHist(MyCertIssueHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myCertIssueHistMapper.registMyCertIssueHist(vo);
		return vo.getCertNo();
	}

	/**
	 * 증명서발급 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyCertIssueHist(MyCertIssueHistVO vo) throws Exception {
		myCertIssueHistMapper.modifyMyCertIssueHist(vo);
	}

	/**
	 * 증명서발급 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyCertIssueHist(MyCertIssueHistVO vo) throws Exception {
		myCertIssueHistMapper.removeMyCertIssueHist(vo);
	}

	/**
	 * 증명서발급 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueHistVO
	 * @return 조회한 증명서발급 변경이력
	 * @exception Exception
	 */
	@Override
	public MyCertIssueHistVO retrieveMyCertIssueHist(MyCertIssueHistVO vo) throws Exception {
		MyCertIssueHistVO resultVO = myCertIssueHistMapper.retrieveMyCertIssueHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 증명서발급 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyCertIssueHistList(CmmDefaultVO searchVO) throws Exception {
		return myCertIssueHistMapper.retrieveMyCertIssueHistList(searchVO);
	}

	/**
	 * 증명서발급 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyCertIssueHistListCnt(CmmDefaultVO searchVO) {
		return myCertIssueHistMapper.retrieveMyCertIssueHistListCnt(searchVO);
	}

}
