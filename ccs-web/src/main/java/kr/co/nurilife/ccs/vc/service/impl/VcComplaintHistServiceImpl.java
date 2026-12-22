package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcComplaintHistService;
import kr.co.nurilife.ccs.vc.service.VcComplaintHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcComplaintHistServiceImpl.java
 * @Description : 민원 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     신미경         최초생성
 * @ 2017.08.08     박지영         CSR-2017-0041 개인정보 마스킹 적용
 * @ 2020.12.19     김성훈         CSR-2020-0841 성능 개선(인덱스 힌트 추가)
 * @ 2023.08.27     임재현         CSR-2023-0623 금감원 지적사항 반영
 * @ 2023.09.24     최동욱         CSR-2023-0714 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcComplaintHistService")
public class VcComplaintHistServiceImpl extends EgovAbstractServiceImpl implements VcComplaintHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintHistServiceImpl.class);

	/** VcComplaintHistDAO */
	@Resource(name = "vcComplaintHistDAO")
	private VcComplaintHistDAO vcComplaintHistDAO;

	/**
	 * 민원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcComplaintHistDAO.insertVcComplaintHist(vo);
		return vo.getComplaintNo();
	}

	/**
	 * 민원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		vcComplaintHistDAO.updateVcComplaintHist(vo);
	}

	/**
	 * 민원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		vcComplaintHistDAO.deleteVcComplaintHist(vo);
	}

	/**
	 * 민원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintHistVO
	 * @return 조회한 민원 변경이력
	 * @exception Exception
	 */
	@Override
	public VcComplaintHistVO selectVcComplaintHist(VcComplaintHistVO vo) throws Exception {
		VcComplaintHistVO resultVO = vcComplaintHistDAO.selectVcComplaintHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 민원 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcComplaintHistList(CmmDefaultVO searchVO) throws Exception {
		return vcComplaintHistDAO.selectVcComplaintHistList(searchVO);
	}

	/**
	 * 민원 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcComplaintHistListTotCnt(CmmDefaultVO searchVO) {
		return vcComplaintHistDAO.selectVcComplaintHistListTotCnt(searchVO);
	}

}
