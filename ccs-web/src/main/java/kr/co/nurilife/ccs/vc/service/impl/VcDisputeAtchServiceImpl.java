package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcDisputeAtchService;
import kr.co.nurilife.ccs.vc.service.VcDisputeAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcDisputeAtchServiceImpl.java
 * @Description : 분쟁조정 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     서준호         최초생성
 * @ 2018.12.27     황보람         CSR-2018-0894 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcDisputeAtchService")
public class VcDisputeAtchServiceImpl extends EgovAbstractServiceImpl implements VcDisputeAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeAtchServiceImpl.class);

	/** VcDisputeAtchDAO */
	@Resource(name = "vcDisputeAtchDAO")
	private VcDisputeAtchDAO vcDisputeAtchDAO;

	/**
	 * 분쟁조정 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcDisputeAtchDAO.insertVcDisputeAtch(vo);
		return vo.getDisputeNo();
	}

	/**
	 * 분쟁조정 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		vcDisputeAtchDAO.updateVcDisputeAtch(vo);
	}

	/**
	 * 분쟁조정 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		vcDisputeAtchDAO.deleteVcDisputeAtch(vo);
	}

	/**
	 * 분쟁조정 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAtchVO
	 * @return 조회한 분쟁조정 첨부
	 * @exception Exception
	 */
	@Override
	public VcDisputeAtchVO selectVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		VcDisputeAtchVO resultVO = vcDisputeAtchDAO.selectVcDisputeAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 분쟁조정 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcDisputeAtchList(CmmDefaultVO searchVO) throws Exception {
		return vcDisputeAtchDAO.selectVcDisputeAtchList(searchVO);
	}

	/**
	 * 분쟁조정 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcDisputeAtchListTotCnt(CmmDefaultVO searchVO) {
		return vcDisputeAtchDAO.selectVcDisputeAtchListTotCnt(searchVO);
	}

}
