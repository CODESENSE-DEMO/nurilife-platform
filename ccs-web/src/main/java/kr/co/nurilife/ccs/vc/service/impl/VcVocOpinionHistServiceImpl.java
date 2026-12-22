package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionHistService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcVocOpinionHistServiceImpl.java
 * @Description : 고객의소리 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     황보람         최초생성
 * @ 2014.12.08     오지은         CSR-2014-0773 조회조건 추가
 * @ 2015.02.05     장혜린         CSR-2015-0292 상품 개정 반영
 * @ 2023.10.20     권혁진         CSR-2023-0135 조회조건 추가
 * @ 2024.03.06     서준호         CSR-2024-0111 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcVocOpinionHistService")
public class VcVocOpinionHistServiceImpl extends EgovAbstractServiceImpl implements VcVocOpinionHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionHistServiceImpl.class);

	/** VcVocOpinionHistDAO */
	@Resource(name = "vcVocOpinionHistDAO")
	private VcVocOpinionHistDAO vcVocOpinionHistDAO;

	/**
	 * 고객의소리 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcVocOpinionHistDAO.insertVcVocOpinionHist(vo);
		return vo.getVocNo();
	}

	/**
	 * 고객의소리 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		vcVocOpinionHistDAO.updateVcVocOpinionHist(vo);
	}

	/**
	 * 고객의소리 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		vcVocOpinionHistDAO.deleteVcVocOpinionHist(vo);
	}

	/**
	 * 고객의소리 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionHistVO
	 * @return 조회한 고객의소리 변경이력
	 * @exception Exception
	 */
	@Override
	public VcVocOpinionHistVO selectVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception {
		VcVocOpinionHistVO resultVO = vcVocOpinionHistDAO.selectVcVocOpinionHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객의소리 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcVocOpinionHistList(CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionHistDAO.selectVcVocOpinionHistList(searchVO);
	}

	/**
	 * 고객의소리 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcVocOpinionHistListTotCnt(CmmDefaultVO searchVO) {
		return vcVocOpinionHistDAO.selectVcVocOpinionHistListTotCnt(searchVO);
	}

}
