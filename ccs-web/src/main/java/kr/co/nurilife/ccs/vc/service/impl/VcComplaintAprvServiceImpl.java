package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcComplaintAprvService;
import kr.co.nurilife.ccs.vc.service.VcComplaintAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcComplaintAprvServiceImpl.java
 * @Description : 민원 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     신미경         최초생성
 * @ 2017.02.08     박지영         CSR-2017-0828 차세대 전환 대응
 * @ 2018.07.22     신미경         CSR-2018-0025 예외처리 보완
 * @ 2024.06.10     조은비         CSR-2024-0070 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcComplaintAprvService")
public class VcComplaintAprvServiceImpl extends EgovAbstractServiceImpl implements VcComplaintAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintAprvServiceImpl.class);

	/** VcComplaintAprvDAO */
	@Resource(name = "vcComplaintAprvDAO")
	private VcComplaintAprvDAO vcComplaintAprvDAO;

	/**
	 * 민원 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcComplaintAprvDAO.insertVcComplaintAprv(vo);
		return vo.getComplaintNo();
	}

	/**
	 * 민원 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		vcComplaintAprvDAO.updateVcComplaintAprv(vo);
	}

	/**
	 * 민원 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		vcComplaintAprvDAO.deleteVcComplaintAprv(vo);
	}

	/**
	 * 민원 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAprvVO
	 * @return 조회한 민원 결재
	 * @exception Exception
	 */
	@Override
	public VcComplaintAprvVO selectVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		VcComplaintAprvVO resultVO = vcComplaintAprvDAO.selectVcComplaintAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 민원 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcComplaintAprvList(CmmDefaultVO searchVO) throws Exception {
		return vcComplaintAprvDAO.selectVcComplaintAprvList(searchVO);
	}

	/**
	 * 민원 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcComplaintAprvListTotCnt(CmmDefaultVO searchVO) {
		return vcComplaintAprvDAO.selectVcComplaintAprvListTotCnt(searchVO);
	}

}
