package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcRemedyAtchService;
import kr.co.nurilife.ccs.vc.service.VcRemedyAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcRemedyAtchServiceImpl.java
 * @Description : 개선과제 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     박지영         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcRemedyAtchService")
public class VcRemedyAtchServiceImpl extends EgovAbstractServiceImpl implements VcRemedyAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyAtchServiceImpl.class);

	/** VcRemedyAtchDAO */
	@Resource(name = "vcRemedyAtchDAO")
	private VcRemedyAtchDAO vcRemedyAtchDAO;

	/**
	 * 개선과제 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcRemedyAtchDAO.insertVcRemedyAtch(vo);
		return vo.getRemedyNo();
	}

	/**
	 * 개선과제 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		vcRemedyAtchDAO.updateVcRemedyAtch(vo);
	}

	/**
	 * 개선과제 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		vcRemedyAtchDAO.deleteVcRemedyAtch(vo);
	}

	/**
	 * 개선과제 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyAtchVO
	 * @return 조회한 개선과제 첨부
	 * @exception Exception
	 */
	@Override
	public VcRemedyAtchVO selectVcRemedyAtch(VcRemedyAtchVO vo) throws Exception {
		VcRemedyAtchVO resultVO = vcRemedyAtchDAO.selectVcRemedyAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 개선과제 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcRemedyAtchList(CmmDefaultVO searchVO) throws Exception {
		return vcRemedyAtchDAO.selectVcRemedyAtchList(searchVO);
	}

	/**
	 * 개선과제 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcRemedyAtchListTotCnt(CmmDefaultVO searchVO) {
		return vcRemedyAtchDAO.selectVcRemedyAtchListTotCnt(searchVO);
	}

}
