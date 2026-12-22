package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpKpiMonClsService;
import kr.co.nurilife.dws.kp.service.KpKpiMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpKpiMonClsServiceImpl.java
 * @Description : 핵심지표 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     최동욱         최초생성
 * @ 2019.10.05     서준호         CSR-2019-0787 불필요 로그 정리
 * @ 2024.03.16     서준호         CSR-2024-0836 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpKpiMonClsService")
public class KpKpiMonClsServiceImpl extends EgovAbstractServiceImpl implements KpKpiMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiMonClsServiceImpl.class);

	/** KpKpiMonClsMapper */
	@Resource(name = "kpKpiMonClsMapper")
	private KpKpiMonClsMapper kpKpiMonClsMapper;

	/**
	 * 핵심지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpKpiMonCls(KpKpiMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpKpiMonClsMapper.registKpKpiMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 핵심지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpKpiMonCls(KpKpiMonClsVO vo) throws Exception {
		kpKpiMonClsMapper.modifyKpKpiMonCls(vo);
	}

	/**
	 * 핵심지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpKpiMonCls(KpKpiMonClsVO vo) throws Exception {
		kpKpiMonClsMapper.removeKpKpiMonCls(vo);
	}

	/**
	 * 핵심지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiMonClsVO
	 * @return 조회한 핵심지표 월마감
	 * @exception Exception
	 */
	@Override
	public KpKpiMonClsVO retrieveKpKpiMonCls(KpKpiMonClsVO vo) throws Exception {
		KpKpiMonClsVO resultVO = kpKpiMonClsMapper.retrieveKpKpiMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 핵심지표 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpKpiMonClsList(CmmDefaultVO searchVO) throws Exception {
		return kpKpiMonClsMapper.retrieveKpKpiMonClsList(searchVO);
	}

	/**
	 * 핵심지표 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpKpiMonClsListCnt(CmmDefaultVO searchVO) {
		return kpKpiMonClsMapper.retrieveKpKpiMonClsListCnt(searchVO);
	}

}
