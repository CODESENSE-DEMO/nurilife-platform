package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwJudgeHistService;
import kr.co.nurilife.nbs.uw.service.UwJudgeHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwJudgeHistServiceImpl.java
 * @Description : 심사이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     오지은         최초생성
 * @ 2016.04.21     정수진         CSR-2016-0460 차세대 전환 대응
 * @ 2021.02.25     황보람         CSR-2021-0783 예외처리 보완
 * @ 2021.06.07     임재현         CSR-2021-0302 운영 오류 수정
 * @ 2024.01.23     임재현         CSR-2024-0322 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwJudgeHistService")
public class UwJudgeHistServiceImpl extends EgovAbstractServiceImpl implements UwJudgeHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwJudgeHistServiceImpl.class);

	/** UwJudgeHistDAO */
	@Resource(name = "uwJudgeHistDAO")
	private UwJudgeHistDAO uwJudgeHistDAO;

	/**
	 * 심사이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwJudgeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwJudgeHistDAO.insertUwJudgeHist(vo);
		return vo.getContNo();
	}

	/**
	 * 심사이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwJudgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		uwJudgeHistDAO.updateUwJudgeHist(vo);
	}

	/**
	 * 심사이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwJudgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		uwJudgeHistDAO.deleteUwJudgeHist(vo);
	}

	/**
	 * 심사이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwJudgeHistVO
	 * @return 조회한 심사이력
	 * @exception Exception
	 */
	@Override
	public UwJudgeHistVO selectUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		UwJudgeHistVO resultVO = uwJudgeHistDAO.selectUwJudgeHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 심사이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwJudgeHistList(CmmDefaultVO searchVO) throws Exception {
		return uwJudgeHistDAO.selectUwJudgeHistList(searchVO);
	}

	/**
	 * 심사이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwJudgeHistListTotCnt(CmmDefaultVO searchVO) {
		return uwJudgeHistDAO.selectUwJudgeHistListTotCnt(searchVO);
	}

}
