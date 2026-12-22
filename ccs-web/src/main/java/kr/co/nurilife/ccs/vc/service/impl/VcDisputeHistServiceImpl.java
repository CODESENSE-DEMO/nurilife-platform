package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcDisputeHistService;
import kr.co.nurilife.ccs.vc.service.VcDisputeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcDisputeHistServiceImpl.java
 * @Description : 분쟁조정 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     장혜린         최초생성
 * @ 2017.04.26     정수진         CSR-2017-0325 권한 체크 추가
 * @ 2017.05.23     윤태식         CSR-2017-0076 권한 체크 추가
 * @ 2017.09.17     조은비         CSR-2017-0560 컬럼 추가에 따른 수정
 * @ 2021.08.28     최동욱         CSR-2021-0318 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcDisputeHistService")
public class VcDisputeHistServiceImpl extends EgovAbstractServiceImpl implements VcDisputeHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeHistServiceImpl.class);

	/** VcDisputeHistDAO */
	@Resource(name = "vcDisputeHistDAO")
	private VcDisputeHistDAO vcDisputeHistDAO;

	/**
	 * 분쟁조정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcDisputeHistDAO.insertVcDisputeHist(vo);
		return vo.getDisputeNo();
	}

	/**
	 * 분쟁조정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		vcDisputeHistDAO.updateVcDisputeHist(vo);
	}

	/**
	 * 분쟁조정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		vcDisputeHistDAO.deleteVcDisputeHist(vo);
	}

	/**
	 * 분쟁조정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeHistVO
	 * @return 조회한 분쟁조정 변경이력
	 * @exception Exception
	 */
	@Override
	public VcDisputeHistVO selectVcDisputeHist(VcDisputeHistVO vo) throws Exception {
		VcDisputeHistVO resultVO = vcDisputeHistDAO.selectVcDisputeHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 분쟁조정 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcDisputeHistList(CmmDefaultVO searchVO) throws Exception {
		return vcDisputeHistDAO.selectVcDisputeHistList(searchVO);
	}

	/**
	 * 분쟁조정 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcDisputeHistListTotCnt(CmmDefaultVO searchVO) {
		return vcDisputeHistDAO.selectVcDisputeHistListTotCnt(searchVO);
	}

}
