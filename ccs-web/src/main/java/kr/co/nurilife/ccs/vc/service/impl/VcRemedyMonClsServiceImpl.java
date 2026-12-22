package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcRemedyMonClsService;
import kr.co.nurilife.ccs.vc.service.VcRemedyMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcRemedyMonClsServiceImpl.java
 * @Description : 개선과제 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     신미경         최초생성
 * @ 2018.05.23     윤태식         CSR-2018-0191 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcRemedyMonClsService")
public class VcRemedyMonClsServiceImpl extends EgovAbstractServiceImpl implements VcRemedyMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyMonClsServiceImpl.class);

	/** VcRemedyMonClsDAO */
	@Resource(name = "vcRemedyMonClsDAO")
	private VcRemedyMonClsDAO vcRemedyMonClsDAO;

	/**
	 * 개선과제 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcRemedyMonClsDAO.insertVcRemedyMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 개선과제 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		vcRemedyMonClsDAO.updateVcRemedyMonCls(vo);
	}

	/**
	 * 개선과제 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		vcRemedyMonClsDAO.deleteVcRemedyMonCls(vo);
	}

	/**
	 * 개선과제 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyMonClsVO
	 * @return 조회한 개선과제 월마감
	 * @exception Exception
	 */
	@Override
	public VcRemedyMonClsVO selectVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception {
		VcRemedyMonClsVO resultVO = vcRemedyMonClsDAO.selectVcRemedyMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 개선과제 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcRemedyMonClsList(CmmDefaultVO searchVO) throws Exception {
		return vcRemedyMonClsDAO.selectVcRemedyMonClsList(searchVO);
	}

	/**
	 * 개선과제 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcRemedyMonClsListTotCnt(CmmDefaultVO searchVO) {
		return vcRemedyMonClsDAO.selectVcRemedyMonClsListTotCnt(searchVO);
	}

}
