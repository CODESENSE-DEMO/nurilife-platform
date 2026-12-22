package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcComplaintAtchService;
import kr.co.nurilife.ccs.vc.service.VcComplaintAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcComplaintAtchServiceImpl.java
 * @Description : 민원 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     정수진         최초생성
 * @ 2014.01.26     조은비         CSR-2014-0125 조회조건 추가
 * @ 2014.12.23     김성훈         CSR-2014-0228 금감원 지적사항 반영
 * @ 2021.02.24     권혁진         CSR-2021-0390 정렬순서 변경
 * @ 2022.10.24     황보람         CSR-2022-0853 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcComplaintAtchService")
public class VcComplaintAtchServiceImpl extends EgovAbstractServiceImpl implements VcComplaintAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintAtchServiceImpl.class);

	/** VcComplaintAtchDAO */
	@Resource(name = "vcComplaintAtchDAO")
	private VcComplaintAtchDAO vcComplaintAtchDAO;

	/**
	 * 민원 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcComplaintAtchDAO.insertVcComplaintAtch(vo);
		return vo.getComplaintNo();
	}

	/**
	 * 민원 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		vcComplaintAtchDAO.updateVcComplaintAtch(vo);
	}

	/**
	 * 민원 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		vcComplaintAtchDAO.deleteVcComplaintAtch(vo);
	}

	/**
	 * 민원 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAtchVO
	 * @return 조회한 민원 첨부
	 * @exception Exception
	 */
	@Override
	public VcComplaintAtchVO selectVcComplaintAtch(VcComplaintAtchVO vo) throws Exception {
		VcComplaintAtchVO resultVO = vcComplaintAtchDAO.selectVcComplaintAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 민원 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcComplaintAtchList(CmmDefaultVO searchVO) throws Exception {
		return vcComplaintAtchDAO.selectVcComplaintAtchList(searchVO);
	}

	/**
	 * 민원 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcComplaintAtchListTotCnt(CmmDefaultVO searchVO) {
		return vcComplaintAtchDAO.selectVcComplaintAtchListTotCnt(searchVO);
	}

}
