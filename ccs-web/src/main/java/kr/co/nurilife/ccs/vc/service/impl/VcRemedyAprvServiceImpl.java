package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcRemedyAprvService;
import kr.co.nurilife.ccs.vc.service.VcRemedyAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcRemedyAprvServiceImpl.java
 * @Description : 개선과제 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     황보람         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcRemedyAprvService")
public class VcRemedyAprvServiceImpl extends EgovAbstractServiceImpl implements VcRemedyAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyAprvServiceImpl.class);

	/** VcRemedyAprvDAO */
	@Resource(name = "vcRemedyAprvDAO")
	private VcRemedyAprvDAO vcRemedyAprvDAO;

	/**
	 * 개선과제 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcRemedyAprvDAO.insertVcRemedyAprv(vo);
		return vo.getRemedyNo();
	}

	/**
	 * 개선과제 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		vcRemedyAprvDAO.updateVcRemedyAprv(vo);
	}

	/**
	 * 개선과제 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		vcRemedyAprvDAO.deleteVcRemedyAprv(vo);
	}

	/**
	 * 개선과제 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyAprvVO
	 * @return 조회한 개선과제 결재
	 * @exception Exception
	 */
	@Override
	public VcRemedyAprvVO selectVcRemedyAprv(VcRemedyAprvVO vo) throws Exception {
		VcRemedyAprvVO resultVO = vcRemedyAprvDAO.selectVcRemedyAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 개선과제 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcRemedyAprvList(CmmDefaultVO searchVO) throws Exception {
		return vcRemedyAprvDAO.selectVcRemedyAprvList(searchVO);
	}

	/**
	 * 개선과제 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcRemedyAprvListTotCnt(CmmDefaultVO searchVO) {
		return vcRemedyAprvDAO.selectVcRemedyAprvListTotCnt(searchVO);
	}

}
