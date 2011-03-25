package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwExtraPremService;
import kr.co.nurilife.nbs.uw.service.UwExtraPremVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwExtraPremServiceImpl.java
 * @Description : 할증 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.27     최동욱         최초생성
 * @ 2018.08.16     정수진         CSR-2018-0606 화면 항목 변경
 * @ 2021.10.09     서준호         CSR-2021-0541 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwExtraPremService")
public class UwExtraPremServiceImpl extends EgovAbstractServiceImpl implements UwExtraPremService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwExtraPremServiceImpl.class);

	/** UwExtraPremDAO */
	@Resource(name = "uwExtraPremDAO")
	private UwExtraPremDAO uwExtraPremDAO;

	/**
	 * 할증을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwExtraPremVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwExtraPrem(UwExtraPremVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwExtraPremDAO.insertUwExtraPrem(vo);
		return vo.getContNo();
	}

	/**
	 * 할증을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwExtraPremVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwExtraPrem(UwExtraPremVO vo) throws Exception {
		uwExtraPremDAO.updateUwExtraPrem(vo);
	}

	/**
	 * 할증을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwExtraPremVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwExtraPrem(UwExtraPremVO vo) throws Exception {
		uwExtraPremDAO.deleteUwExtraPrem(vo);
	}

	/**
	 * 할증을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExtraPremVO
	 * @return 조회한 할증
	 * @exception Exception
	 */
	@Override
	public UwExtraPremVO selectUwExtraPrem(UwExtraPremVO vo) throws Exception {
		UwExtraPremVO resultVO = uwExtraPremDAO.selectUwExtraPrem(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 할증 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할증 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwExtraPremList(CmmDefaultVO searchVO) throws Exception {
		return uwExtraPremDAO.selectUwExtraPremList(searchVO);
	}

	/**
	 * 할증 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할증 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwExtraPremListTotCnt(CmmDefaultVO searchVO) {
		return uwExtraPremDAO.selectUwExtraPremListTotCnt(searchVO);
	}

}
