package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmTemplateAprvService;
import kr.co.nurilife.ccs.sm.service.SmTemplateAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmTemplateAprvServiceImpl.java
 * @Description : 메시지템플릿 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     오지은         최초생성
 * @ 2014.12.18     한승우         CSR-2014-0795 신규 상품 대응
 * @ 2018.09.01     이정민         CSR-2018-0272 운영 오류 수정
 * @ 2023.09.12     임재현         CSR-2023-0822 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smTemplateAprvService")
public class SmTemplateAprvServiceImpl extends EgovAbstractServiceImpl implements SmTemplateAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateAprvServiceImpl.class);

	/** SmTemplateAprvDAO */
	@Resource(name = "smTemplateAprvDAO")
	private SmTemplateAprvDAO smTemplateAprvDAO;

	/**
	 * 메시지템플릿 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smTemplateAprvDAO.insertSmTemplateAprv(vo);
		return vo.getTemplateNo();
	}

	/**
	 * 메시지템플릿 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		smTemplateAprvDAO.updateSmTemplateAprv(vo);
	}

	/**
	 * 메시지템플릿 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		smTemplateAprvDAO.deleteSmTemplateAprv(vo);
	}

	/**
	 * 메시지템플릿 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAprvVO
	 * @return 조회한 메시지템플릿 결재
	 * @exception Exception
	 */
	@Override
	public SmTemplateAprvVO selectSmTemplateAprv(SmTemplateAprvVO vo) throws Exception {
		SmTemplateAprvVO resultVO = smTemplateAprvDAO.selectSmTemplateAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 메시지템플릿 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmTemplateAprvList(CmmDefaultVO searchVO) throws Exception {
		return smTemplateAprvDAO.selectSmTemplateAprvList(searchVO);
	}

	/**
	 * 메시지템플릿 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmTemplateAprvListTotCnt(CmmDefaultVO searchVO) {
		return smTemplateAprvDAO.selectSmTemplateAprvListTotCnt(searchVO);
	}

}
