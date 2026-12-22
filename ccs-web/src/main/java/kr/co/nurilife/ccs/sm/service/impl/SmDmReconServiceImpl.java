package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmDmReconService;
import kr.co.nurilife.ccs.sm.service.SmDmReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmDmReconServiceImpl.java
 * @Description : 우편발송 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     박지영         최초생성
 * @ 2020.03.19     황보람         CSR-2020-0849 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smDmReconService")
public class SmDmReconServiceImpl extends EgovAbstractServiceImpl implements SmDmReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmReconServiceImpl.class);

	/** SmDmReconDAO */
	@Resource(name = "smDmReconDAO")
	private SmDmReconDAO smDmReconDAO;

	/**
	 * 우편발송 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmDmRecon(SmDmReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smDmReconDAO.insertSmDmRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 우편발송 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmDmRecon(SmDmReconVO vo) throws Exception {
		smDmReconDAO.updateSmDmRecon(vo);
	}

	/**
	 * 우편발송 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmDmRecon(SmDmReconVO vo) throws Exception {
		smDmReconDAO.deleteSmDmRecon(vo);
	}

	/**
	 * 우편발송 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmReconVO
	 * @return 조회한 우편발송 대사
	 * @exception Exception
	 */
	@Override
	public SmDmReconVO selectSmDmRecon(SmDmReconVO vo) throws Exception {
		SmDmReconVO resultVO = smDmReconDAO.selectSmDmRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 우편발송 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmDmReconList(CmmDefaultVO searchVO) throws Exception {
		return smDmReconDAO.selectSmDmReconList(searchVO);
	}

	/**
	 * 우편발송 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmDmReconListTotCnt(CmmDefaultVO searchVO) {
		return smDmReconDAO.selectSmDmReconListTotCnt(searchVO);
	}

}
