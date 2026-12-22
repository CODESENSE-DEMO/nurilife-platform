package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcRemedyHistService;
import kr.co.nurilife.ccs.vc.service.VcRemedyHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcRemedyHistServiceImpl.java
 * @Description : 개선과제 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     이정민         최초생성
 * @ 2016.10.16     신미경         CSR-2016-0353 페이징 오류 수정
 * @ 2020.01.06     윤태식         CSR-2020-0867 운영 오류 수정
 * @ 2021.01.15     권혁진         CSR-2021-0071 운영 오류 수정
 * @ 2023.12.03     황보람         CSR-2023-0786 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcRemedyHistService")
public class VcRemedyHistServiceImpl extends EgovAbstractServiceImpl implements VcRemedyHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyHistServiceImpl.class);

	/** VcRemedyHistDAO */
	@Resource(name = "vcRemedyHistDAO")
	private VcRemedyHistDAO vcRemedyHistDAO;

	/**
	 * 개선과제 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcRemedyHistDAO.insertVcRemedyHist(vo);
		return vo.getRemedyNo();
	}

	/**
	 * 개선과제 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		vcRemedyHistDAO.updateVcRemedyHist(vo);
	}

	/**
	 * 개선과제 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		vcRemedyHistDAO.deleteVcRemedyHist(vo);
	}

	/**
	 * 개선과제 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyHistVO
	 * @return 조회한 개선과제 변경이력
	 * @exception Exception
	 */
	@Override
	public VcRemedyHistVO selectVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		VcRemedyHistVO resultVO = vcRemedyHistDAO.selectVcRemedyHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 개선과제 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcRemedyHistList(CmmDefaultVO searchVO) throws Exception {
		return vcRemedyHistDAO.selectVcRemedyHistList(searchVO);
	}

	/**
	 * 개선과제 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcRemedyHistListTotCnt(CmmDefaultVO searchVO) {
		return vcRemedyHistDAO.selectVcRemedyHistListTotCnt(searchVO);
	}

}
