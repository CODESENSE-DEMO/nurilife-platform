package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcDisputeNotiService;
import kr.co.nurilife.ccs.vc.service.VcDisputeNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcDisputeNotiServiceImpl.java
 * @Description : 분쟁조정 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcDisputeNotiService")
public class VcDisputeNotiServiceImpl extends EgovAbstractServiceImpl implements VcDisputeNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeNotiServiceImpl.class);

	/** VcDisputeNotiDAO */
	@Resource(name = "vcDisputeNotiDAO")
	private VcDisputeNotiDAO vcDisputeNotiDAO;

	/**
	 * 분쟁조정 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcDisputeNoti(VcDisputeNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcDisputeNotiDAO.insertVcDisputeNoti(vo);
		return vo.getDisputeNo();
	}

	/**
	 * 분쟁조정 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcDisputeNoti(VcDisputeNotiVO vo) throws Exception {
		vcDisputeNotiDAO.updateVcDisputeNoti(vo);
	}

	/**
	 * 분쟁조정 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcDisputeNoti(VcDisputeNotiVO vo) throws Exception {
		vcDisputeNotiDAO.deleteVcDisputeNoti(vo);
	}

	/**
	 * 분쟁조정 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeNotiVO
	 * @return 조회한 분쟁조정 통지
	 * @exception Exception
	 */
	@Override
	public VcDisputeNotiVO selectVcDisputeNoti(VcDisputeNotiVO vo) throws Exception {
		VcDisputeNotiVO resultVO = vcDisputeNotiDAO.selectVcDisputeNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 분쟁조정 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcDisputeNotiList(CmmDefaultVO searchVO) throws Exception {
		return vcDisputeNotiDAO.selectVcDisputeNotiList(searchVO);
	}

	/**
	 * 분쟁조정 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcDisputeNotiListTotCnt(CmmDefaultVO searchVO) {
		return vcDisputeNotiDAO.selectVcDisputeNotiListTotCnt(searchVO);
	}

}
