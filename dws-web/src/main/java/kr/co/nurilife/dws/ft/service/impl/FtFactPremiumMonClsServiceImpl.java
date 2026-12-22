package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactPremiumMonClsService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactPremiumMonClsServiceImpl.java
 * @Description : 수입보험료팩트 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     강민호         최초생성
 * @ 2018.04.15     박지영         CSR-2018-0843 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactPremiumMonClsService")
public class FtFactPremiumMonClsServiceImpl extends EgovAbstractServiceImpl implements FtFactPremiumMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumMonClsServiceImpl.class);

	/** FtFactPremiumMonClsMapper */
	@Resource(name = "ftFactPremiumMonClsMapper")
	private FtFactPremiumMonClsMapper ftFactPremiumMonClsMapper;

	/**
	 * 수입보험료팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactPremiumMonClsMapper.registFtFactPremiumMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 수입보험료팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception {
		ftFactPremiumMonClsMapper.modifyFtFactPremiumMonCls(vo);
	}

	/**
	 * 수입보험료팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception {
		ftFactPremiumMonClsMapper.removeFtFactPremiumMonCls(vo);
	}

	/**
	 * 수입보험료팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return 조회한 수입보험료팩트 월마감
	 * @exception Exception
	 */
	@Override
	public FtFactPremiumMonClsVO retrieveFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception {
		FtFactPremiumMonClsVO resultVO = ftFactPremiumMonClsMapper.retrieveFtFactPremiumMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수입보험료팩트 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactPremiumMonClsList(CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumMonClsMapper.retrieveFtFactPremiumMonClsList(searchVO);
	}

	/**
	 * 수입보험료팩트 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactPremiumMonClsListCnt(CmmDefaultVO searchVO) {
		return ftFactPremiumMonClsMapper.retrieveFtFactPremiumMonClsListCnt(searchVO);
	}

}
