package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cmm.service.CmmCodeService;
import kr.co.nurilife.nbs.cmm.service.CmmCodeVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmmCodeServiceImpl.java
 * @Description : 공통코드그룹 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     장혜린         최초생성
 * @ 2016.08.11     권혁진         CSR-2016-0688 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmmCodeService")
public class CmmCodeServiceImpl extends EgovAbstractServiceImpl implements CmmCodeService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmCodeServiceImpl.class);

	/** CmmCodeDAO */
	@Resource(name = "cmmCodeDAO")
	private CmmCodeDAO cmmCodeDAO;

	/**
	 * 공통코드그룹을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmCodeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCmmCode(CmmCodeVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		cmmCodeDAO.insertCmmCode(vo);
		return vo.getCodeId();
	}

	/**
	 * 공통코드그룹을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmCodeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCmmCode(CmmCodeVO vo) throws Exception {
		cmmCodeDAO.updateCmmCode(vo);
	}

	/**
	 * 공통코드그룹을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmCodeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCmmCode(CmmCodeVO vo) throws Exception {
		cmmCodeDAO.deleteCmmCode(vo);
	}

	/**
	 * 공통코드그룹을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmCodeVO
	 * @return 조회한 공통코드그룹
	 * @exception Exception
	 */
	@Override
	public CmmCodeVO selectCmmCode(CmmCodeVO vo) throws Exception {
		CmmCodeVO resultVO = cmmCodeDAO.selectCmmCode(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공통코드그룹 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통코드그룹 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCmmCodeList(CmmDefaultVO searchVO) throws Exception {
		return cmmCodeDAO.selectCmmCodeList(searchVO);
	}

	/**
	 * 공통코드그룹 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통코드그룹 총 갯수
	 * @exception
	 */
	@Override
	public int selectCmmCodeListTotCnt(CmmDefaultVO searchVO) {
		return cmmCodeDAO.selectCmmCodeListTotCnt(searchVO);
	}

}
