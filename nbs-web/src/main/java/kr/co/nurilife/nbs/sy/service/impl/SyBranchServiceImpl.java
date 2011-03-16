package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.sy.service.SyBranchService;
import kr.co.nurilife.nbs.sy.service.SyBranchVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SyBranchServiceImpl.java
 * @Description : 지점 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     황보람         최초생성
 * @ 2014.01.11     윤태식         CSR-2014-0900 신규 상품 대응
 * @ 2015.07.13     한승우         CSR-2015-0288 성능 개선(인덱스 힌트 추가)
 * @ 2017.02.07     최동욱         CSR-2017-0844 예외처리 보완
 * @ 2017.08.24     한승우         CSR-2017-0799 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("syBranchService")
public class SyBranchServiceImpl extends EgovAbstractServiceImpl implements SyBranchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyBranchServiceImpl.class);

	/** SyBranchDAO */
	@Resource(name = "syBranchDAO")
	private SyBranchDAO syBranchDAO;

	/**
	 * 지점을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyBranchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSyBranch(SyBranchVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		syBranchDAO.insertSyBranch(vo);
		return vo.getBranchCd();
	}

	/**
	 * 지점을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyBranchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSyBranch(SyBranchVO vo) throws Exception {
		syBranchDAO.updateSyBranch(vo);
	}

	/**
	 * 지점을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyBranchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSyBranch(SyBranchVO vo) throws Exception {
		syBranchDAO.deleteSyBranch(vo);
	}

	/**
	 * 지점을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyBranchVO
	 * @return 조회한 지점
	 * @exception Exception
	 */
	@Override
	public SyBranchVO selectSyBranch(SyBranchVO vo) throws Exception {
		SyBranchVO resultVO = syBranchDAO.selectSyBranch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지점 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지점 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSyBranchList(CmmDefaultVO searchVO) throws Exception {
		return syBranchDAO.selectSyBranchList(searchVO);
	}

	/**
	 * 지점 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지점 총 갯수
	 * @exception
	 */
	@Override
	public int selectSyBranchListTotCnt(CmmDefaultVO searchVO) {
		return syBranchDAO.selectSyBranchListTotCnt(searchVO);
	}

}
