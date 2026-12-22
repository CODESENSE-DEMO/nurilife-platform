package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcComplaintDtlService;
import kr.co.nurilife.ccs.vc.service.VcComplaintDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcComplaintDtlServiceImpl.java
 * @Description : 민원 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     한승우         최초생성
 * @ 2016.09.05     정수진         CSR-2016-0517 불필요 로그 정리
 * @ 2016.10.23     한승우         CSR-2016-0584 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcComplaintDtlService")
public class VcComplaintDtlServiceImpl extends EgovAbstractServiceImpl implements VcComplaintDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintDtlServiceImpl.class);

	/** VcComplaintDtlDAO */
	@Resource(name = "vcComplaintDtlDAO")
	private VcComplaintDtlDAO vcComplaintDtlDAO;

	/**
	 * 민원 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcComplaintDtlDAO.insertVcComplaintDtl(vo);
		return vo.getComplaintNo();
	}

	/**
	 * 민원 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		vcComplaintDtlDAO.updateVcComplaintDtl(vo);
	}

	/**
	 * 민원 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		vcComplaintDtlDAO.deleteVcComplaintDtl(vo);
	}

	/**
	 * 민원 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintDtlVO
	 * @return 조회한 민원 상세
	 * @exception Exception
	 */
	@Override
	public VcComplaintDtlVO selectVcComplaintDtl(VcComplaintDtlVO vo) throws Exception {
		VcComplaintDtlVO resultVO = vcComplaintDtlDAO.selectVcComplaintDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 민원 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcComplaintDtlList(CmmDefaultVO searchVO) throws Exception {
		return vcComplaintDtlDAO.selectVcComplaintDtlList(searchVO);
	}

	/**
	 * 민원 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcComplaintDtlListTotCnt(CmmDefaultVO searchVO) {
		return vcComplaintDtlDAO.selectVcComplaintDtlListTotCnt(searchVO);
	}

}
