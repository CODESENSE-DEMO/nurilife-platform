package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfCommissionMonClsService;
import kr.co.nurilife.sfa.pf.service.PfCommissionMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfCommissionMonClsServiceImpl.java
 * @Description : 모집수수료 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     최동욱         최초생성
 * @ 2016.09.04     조은비         CSR-2016-0347 정렬순서 변경
 * @ 2019.10.02     한승우         CSR-2019-0615 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfCommissionMonClsService")
public class PfCommissionMonClsServiceImpl extends EgovAbstractServiceImpl implements PfCommissionMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionMonClsServiceImpl.class);

	/** PfCommissionMonClsMapper */
	@Resource(name = "pfCommissionMonClsMapper")
	private PfCommissionMonClsMapper pfCommissionMonClsMapper;

	/**
	 * 모집수수료 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfCommissionMonClsMapper.registPfCommissionMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 모집수수료 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception {
		pfCommissionMonClsMapper.modifyPfCommissionMonCls(vo);
	}

	/**
	 * 모집수수료 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception {
		pfCommissionMonClsMapper.removePfCommissionMonCls(vo);
	}

	/**
	 * 모집수수료 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionMonClsVO
	 * @return 조회한 모집수수료 월마감
	 * @exception Exception
	 */
	@Override
	public PfCommissionMonClsVO retrievePfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception {
		PfCommissionMonClsVO resultVO = pfCommissionMonClsMapper.retrievePfCommissionMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 모집수수료 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfCommissionMonClsList(CmmDefaultVO searchVO) throws Exception {
		return pfCommissionMonClsMapper.retrievePfCommissionMonClsList(searchVO);
	}

	/**
	 * 모집수수료 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfCommissionMonClsListCnt(CmmDefaultVO searchVO) {
		return pfCommissionMonClsMapper.retrievePfCommissionMonClsListCnt(searchVO);
	}

}
