package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmPromotionMonClsService;
import kr.co.nurilife.sfa.cm.service.CmPromotionMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmPromotionMonClsServiceImpl.java
 * @Description : 시책 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     권혁진         최초생성
 * @ 2017.08.28     서준호         CSR-2017-0566 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmPromotionMonClsService")
public class CmPromotionMonClsServiceImpl extends EgovAbstractServiceImpl implements CmPromotionMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionMonClsServiceImpl.class);

	/** CmPromotionMonClsMapper */
	@Resource(name = "cmPromotionMonClsMapper")
	private CmPromotionMonClsMapper cmPromotionMonClsMapper;

	/**
	 * 시책 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmPromotionMonClsMapper.registCmPromotionMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 시책 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception {
		cmPromotionMonClsMapper.modifyCmPromotionMonCls(vo);
	}

	/**
	 * 시책 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception {
		cmPromotionMonClsMapper.removeCmPromotionMonCls(vo);
	}

	/**
	 * 시책 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionMonClsVO
	 * @return 조회한 시책 월마감
	 * @exception Exception
	 */
	@Override
	public CmPromotionMonClsVO retrieveCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception {
		CmPromotionMonClsVO resultVO = cmPromotionMonClsMapper.retrieveCmPromotionMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시책 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmPromotionMonClsList(CmmDefaultVO searchVO) throws Exception {
		return cmPromotionMonClsMapper.retrieveCmPromotionMonClsList(searchVO);
	}

	/**
	 * 시책 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmPromotionMonClsListCnt(CmmDefaultVO searchVO) {
		return cmPromotionMonClsMapper.retrieveCmPromotionMonClsListCnt(searchVO);
	}

}
