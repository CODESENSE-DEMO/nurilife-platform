package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionDaySumService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcVocOpinionDaySumServiceImpl.java
 * @Description : 고객의소리 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     권혁진         최초생성
 * @ 2014.03.17     한승우         CSR-2014-0495 금감원 지적사항 반영
 * @ 2015.10.08     권혁진         CSR-2015-0775 페이징 오류 수정
 * @ 2020.08.18     윤태식         CSR-2020-0489 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcVocOpinionDaySumService")
public class VcVocOpinionDaySumServiceImpl extends EgovAbstractServiceImpl implements VcVocOpinionDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionDaySumServiceImpl.class);

	/** VcVocOpinionDaySumDAO */
	@Resource(name = "vcVocOpinionDaySumDAO")
	private VcVocOpinionDaySumDAO vcVocOpinionDaySumDAO;

	/**
	 * 고객의소리 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcVocOpinionDaySumDAO.insertVcVocOpinionDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 고객의소리 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		vcVocOpinionDaySumDAO.updateVcVocOpinionDaySum(vo);
	}

	/**
	 * 고객의소리 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		vcVocOpinionDaySumDAO.deleteVcVocOpinionDaySum(vo);
	}

	/**
	 * 고객의소리 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return 조회한 고객의소리 일집계
	 * @exception Exception
	 */
	@Override
	public VcVocOpinionDaySumVO selectVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		VcVocOpinionDaySumVO resultVO = vcVocOpinionDaySumDAO.selectVcVocOpinionDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객의소리 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcVocOpinionDaySumList(CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionDaySumDAO.selectVcVocOpinionDaySumList(searchVO);
	}

	/**
	 * 고객의소리 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcVocOpinionDaySumListTotCnt(CmmDefaultVO searchVO) {
		return vcVocOpinionDaySumDAO.selectVcVocOpinionDaySumListTotCnt(searchVO);
	}

}
