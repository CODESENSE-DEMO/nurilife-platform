package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwMedicalService;
import kr.co.nurilife.nbs.uw.service.UwMedicalVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwMedicalServiceImpl.java
 * @Description : 건강검진 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.10     윤태식         최초생성
 * @ 2017.02.01     황보람         CSR-2017-0060 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwMedicalService")
public class UwMedicalServiceImpl extends EgovAbstractServiceImpl implements UwMedicalService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwMedicalServiceImpl.class);

	/** UwMedicalDAO */
	@Resource(name = "uwMedicalDAO")
	private UwMedicalDAO uwMedicalDAO;

	/**
	 * 건강검진을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwMedicalVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwMedical(UwMedicalVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwMedicalDAO.insertUwMedical(vo);
		return vo.getContNo();
	}

	/**
	 * 건강검진을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwMedicalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwMedical(UwMedicalVO vo) throws Exception {
		uwMedicalDAO.updateUwMedical(vo);
	}

	/**
	 * 건강검진을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwMedicalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwMedical(UwMedicalVO vo) throws Exception {
		uwMedicalDAO.deleteUwMedical(vo);
	}

	/**
	 * 건강검진을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwMedicalVO
	 * @return 조회한 건강검진
	 * @exception Exception
	 */
	@Override
	public UwMedicalVO selectUwMedical(UwMedicalVO vo) throws Exception {
		UwMedicalVO resultVO = uwMedicalDAO.selectUwMedical(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 건강검진 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 건강검진 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwMedicalList(CmmDefaultVO searchVO) throws Exception {
		return uwMedicalDAO.selectUwMedicalList(searchVO);
	}

	/**
	 * 건강검진 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 건강검진 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwMedicalListTotCnt(CmmDefaultVO searchVO) {
		return uwMedicalDAO.selectUwMedicalListTotCnt(searchVO);
	}

}
