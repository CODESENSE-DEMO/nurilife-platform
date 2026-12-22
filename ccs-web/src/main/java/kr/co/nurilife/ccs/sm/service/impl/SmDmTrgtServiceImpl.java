package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmDmTrgtService;
import kr.co.nurilife.ccs.sm.service.SmDmTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmDmTrgtServiceImpl.java
 * @Description : 우편발송 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     조은비         최초생성
 * @ 2020.07.01     임재현         CSR-2020-0164 조회조건 추가
 * @ 2022.08.28     최동욱         CSR-2022-0041 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smDmTrgtService")
public class SmDmTrgtServiceImpl extends EgovAbstractServiceImpl implements SmDmTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmTrgtServiceImpl.class);

	/** SmDmTrgtDAO */
	@Resource(name = "smDmTrgtDAO")
	private SmDmTrgtDAO smDmTrgtDAO;

	/**
	 * 우편발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smDmTrgtDAO.insertSmDmTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 우편발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		smDmTrgtDAO.updateSmDmTrgt(vo);
	}

	/**
	 * 우편발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		smDmTrgtDAO.deleteSmDmTrgt(vo);
	}

	/**
	 * 우편발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmTrgtVO
	 * @return 조회한 우편발송 처리대상
	 * @exception Exception
	 */
	@Override
	public SmDmTrgtVO selectSmDmTrgt(SmDmTrgtVO vo) throws Exception {
		SmDmTrgtVO resultVO = smDmTrgtDAO.selectSmDmTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 우편발송 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmDmTrgtList(CmmDefaultVO searchVO) throws Exception {
		return smDmTrgtDAO.selectSmDmTrgtList(searchVO);
	}

	/**
	 * 우편발송 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmDmTrgtListTotCnt(CmmDefaultVO searchVO) {
		return smDmTrgtDAO.selectSmDmTrgtListTotCnt(searchVO);
	}

}
