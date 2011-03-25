package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwExclusionService;
import kr.co.nurilife.nbs.uw.service.UwExclusionVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwExclusionServiceImpl.java
 * @Description : 부담보 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     장혜린         최초생성
 * @ 2020.03.09     임재현         CSR-2020-0451 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwExclusionService")
public class UwExclusionServiceImpl extends EgovAbstractServiceImpl implements UwExclusionService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwExclusionServiceImpl.class);

	/** UwExclusionDAO */
	@Resource(name = "uwExclusionDAO")
	private UwExclusionDAO uwExclusionDAO;

	/**
	 * 부담보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwExclusionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwExclusion(UwExclusionVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwExclusionDAO.insertUwExclusion(vo);
		return vo.getContNo();
	}

	/**
	 * 부담보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwExclusionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwExclusion(UwExclusionVO vo) throws Exception {
		uwExclusionDAO.updateUwExclusion(vo);
	}

	/**
	 * 부담보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwExclusionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwExclusion(UwExclusionVO vo) throws Exception {
		uwExclusionDAO.deleteUwExclusion(vo);
	}

	/**
	 * 부담보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExclusionVO
	 * @return 조회한 부담보
	 * @exception Exception
	 */
	@Override
	public UwExclusionVO selectUwExclusion(UwExclusionVO vo) throws Exception {
		UwExclusionVO resultVO = uwExclusionDAO.selectUwExclusion(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 부담보 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부담보 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwExclusionList(CmmDefaultVO searchVO) throws Exception {
		return uwExclusionDAO.selectUwExclusionList(searchVO);
	}

	/**
	 * 부담보 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부담보 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwExclusionListTotCnt(CmmDefaultVO searchVO) {
		return uwExclusionDAO.selectUwExclusionListTotCnt(searchVO);
	}

}
