package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcDisputeAprvService;
import kr.co.nurilife.ccs.vc.service.VcDisputeAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcDisputeAprvServiceImpl.java
 * @Description : 분쟁조정 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     황보람         최초생성
 * @ 2015.05.20     박지영         CSR-2015-0825 신규 상품 대응
 * @ 2016.06.10     황보람         CSR-2016-0068 운영 오류 수정
 * @ 2021.06.06     서준호         CSR-2021-0895 정렬순서 변경
 * @ 2024.08.11     윤태식         CSR-2024-0103 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcDisputeAprvService")
public class VcDisputeAprvServiceImpl extends EgovAbstractServiceImpl implements VcDisputeAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeAprvServiceImpl.class);

	/** VcDisputeAprvDAO */
	@Resource(name = "vcDisputeAprvDAO")
	private VcDisputeAprvDAO vcDisputeAprvDAO;

	/**
	 * 분쟁조정 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcDisputeAprvDAO.insertVcDisputeAprv(vo);
		return vo.getDisputeNo();
	}

	/**
	 * 분쟁조정 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		vcDisputeAprvDAO.updateVcDisputeAprv(vo);
	}

	/**
	 * 분쟁조정 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		vcDisputeAprvDAO.deleteVcDisputeAprv(vo);
	}

	/**
	 * 분쟁조정 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAprvVO
	 * @return 조회한 분쟁조정 결재
	 * @exception Exception
	 */
	@Override
	public VcDisputeAprvVO selectVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		VcDisputeAprvVO resultVO = vcDisputeAprvDAO.selectVcDisputeAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 분쟁조정 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcDisputeAprvList(CmmDefaultVO searchVO) throws Exception {
		return vcDisputeAprvDAO.selectVcDisputeAprvList(searchVO);
	}

	/**
	 * 분쟁조정 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcDisputeAprvListTotCnt(CmmDefaultVO searchVO) {
		return vcDisputeAprvDAO.selectVcDisputeAprvListTotCnt(searchVO);
	}

}
