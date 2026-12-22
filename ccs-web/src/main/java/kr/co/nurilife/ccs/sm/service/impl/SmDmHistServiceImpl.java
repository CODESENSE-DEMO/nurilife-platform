package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmDmHistService;
import kr.co.nurilife.ccs.sm.service.SmDmHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmDmHistServiceImpl.java
 * @Description : 우편발송 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     신미경         최초생성
 * @ 2014.09.22     정수진         CSR-2014-0454 정렬순서 변경
 * @ 2015.07.26     정수진         CSR-2015-0633 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smDmHistService")
public class SmDmHistServiceImpl extends EgovAbstractServiceImpl implements SmDmHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmHistServiceImpl.class);

	/** SmDmHistDAO */
	@Resource(name = "smDmHistDAO")
	private SmDmHistDAO smDmHistDAO;

	/**
	 * 우편발송 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmDmHist(SmDmHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smDmHistDAO.insertSmDmHist(vo);
		return vo.getDmNo();
	}

	/**
	 * 우편발송 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmDmHist(SmDmHistVO vo) throws Exception {
		smDmHistDAO.updateSmDmHist(vo);
	}

	/**
	 * 우편발송 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmDmHist(SmDmHistVO vo) throws Exception {
		smDmHistDAO.deleteSmDmHist(vo);
	}

	/**
	 * 우편발송 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmHistVO
	 * @return 조회한 우편발송 변경이력
	 * @exception Exception
	 */
	@Override
	public SmDmHistVO selectSmDmHist(SmDmHistVO vo) throws Exception {
		SmDmHistVO resultVO = smDmHistDAO.selectSmDmHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 우편발송 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmDmHistList(CmmDefaultVO searchVO) throws Exception {
		return smDmHistDAO.selectSmDmHistList(searchVO);
	}

	/**
	 * 우편발송 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmDmHistListTotCnt(CmmDefaultVO searchVO) {
		return smDmHistDAO.selectSmDmHistListTotCnt(searchVO);
	}

}
