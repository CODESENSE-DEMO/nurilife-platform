package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionAtchService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcVocOpinionAtchServiceImpl.java
 * @Description : 고객의소리 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     조은비         최초생성
 * @ 2017.03.05     강민호         CSR-2017-0614 화면 항목 변경
 * @ 2017.10.20     정수진         CSR-2017-0551 화면 항목 변경
 * @ 2019.11.04     최동욱         CSR-2019-0218 검색조건 기본값 변경
 * @ 2020.11.03     신미경         CSR-2020-0217 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcVocOpinionAtchService")
public class VcVocOpinionAtchServiceImpl extends EgovAbstractServiceImpl implements VcVocOpinionAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionAtchServiceImpl.class);

	/** VcVocOpinionAtchDAO */
	@Resource(name = "vcVocOpinionAtchDAO")
	private VcVocOpinionAtchDAO vcVocOpinionAtchDAO;

	/**
	 * 고객의소리 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcVocOpinionAtchDAO.insertVcVocOpinionAtch(vo);
		return vo.getVocNo();
	}

	/**
	 * 고객의소리 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		vcVocOpinionAtchDAO.updateVcVocOpinionAtch(vo);
	}

	/**
	 * 고객의소리 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		vcVocOpinionAtchDAO.deleteVcVocOpinionAtch(vo);
	}

	/**
	 * 고객의소리 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionAtchVO
	 * @return 조회한 고객의소리 첨부
	 * @exception Exception
	 */
	@Override
	public VcVocOpinionAtchVO selectVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception {
		VcVocOpinionAtchVO resultVO = vcVocOpinionAtchDAO.selectVcVocOpinionAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객의소리 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcVocOpinionAtchList(CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionAtchDAO.selectVcVocOpinionAtchList(searchVO);
	}

	/**
	 * 고객의소리 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcVocOpinionAtchListTotCnt(CmmDefaultVO searchVO) {
		return vcVocOpinionAtchDAO.selectVcVocOpinionAtchListTotCnt(searchVO);
	}

}
