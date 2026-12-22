package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdNoticeHistService;
import kr.co.nurilife.cpt.bd.service.BdNoticeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdNoticeHistServiceImpl.java
 * @Description : 공지사항 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     최동욱         최초생성
 * @ 2020.07.16     이정민         CSR-2020-0549 예외처리 보완
 * @ 2024.03.13     황보람         CSR-2024-0733 불필요 로그 정리
 * @ 2024.08.16     이정민         CSR-2024-0314 운영 오류 수정
 * @ 2024.11.14     한승우         CSR-2024-0306 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdNoticeHistService")
public class BdNoticeHistServiceImpl extends EgovAbstractServiceImpl implements BdNoticeHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeHistServiceImpl.class);

	/** BdNoticeHistMapper */
	@Resource(name = "bdNoticeHistMapper")
	private BdNoticeHistMapper bdNoticeHistMapper;

	/**
	 * 공지사항 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdNoticeHist(BdNoticeHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdNoticeHistMapper.registBdNoticeHist(vo);
		return vo.getNoticeNo();
	}

	/**
	 * 공지사항 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdNoticeHist(BdNoticeHistVO vo) throws Exception {
		bdNoticeHistMapper.modifyBdNoticeHist(vo);
	}

	/**
	 * 공지사항 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdNoticeHist(BdNoticeHistVO vo) throws Exception {
		bdNoticeHistMapper.removeBdNoticeHist(vo);
	}

	/**
	 * 공지사항 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeHistVO
	 * @return 조회한 공지사항 변경이력
	 * @exception Exception
	 */
	@Override
	public BdNoticeHistVO retrieveBdNoticeHist(BdNoticeHistVO vo) throws Exception {
		BdNoticeHistVO resultVO = bdNoticeHistMapper.retrieveBdNoticeHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공지사항 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdNoticeHistList(CmmDefaultVO searchVO) throws Exception {
		return bdNoticeHistMapper.retrieveBdNoticeHistList(searchVO);
	}

	/**
	 * 공지사항 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdNoticeHistListCnt(CmmDefaultVO searchVO) {
		return bdNoticeHistMapper.retrieveBdNoticeHistListCnt(searchVO);
	}

}
