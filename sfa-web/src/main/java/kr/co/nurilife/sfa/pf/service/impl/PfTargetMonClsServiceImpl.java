package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfTargetMonClsService;
import kr.co.nurilife.sfa.pf.service.PfTargetMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfTargetMonClsServiceImpl.java
 * @Description : 영업목표 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     서준호         최초생성
 * @ 2019.03.21     한승우         CSR-2019-0580 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfTargetMonClsService")
public class PfTargetMonClsServiceImpl extends EgovAbstractServiceImpl implements PfTargetMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetMonClsServiceImpl.class);

	/** PfTargetMonClsMapper */
	@Resource(name = "pfTargetMonClsMapper")
	private PfTargetMonClsMapper pfTargetMonClsMapper;

	/**
	 * 영업목표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfTargetMonCls(PfTargetMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfTargetMonClsMapper.registPfTargetMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 영업목표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfTargetMonCls(PfTargetMonClsVO vo) throws Exception {
		pfTargetMonClsMapper.modifyPfTargetMonCls(vo);
	}

	/**
	 * 영업목표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfTargetMonCls(PfTargetMonClsVO vo) throws Exception {
		pfTargetMonClsMapper.removePfTargetMonCls(vo);
	}

	/**
	 * 영업목표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetMonClsVO
	 * @return 조회한 영업목표 월마감
	 * @exception Exception
	 */
	@Override
	public PfTargetMonClsVO retrievePfTargetMonCls(PfTargetMonClsVO vo) throws Exception {
		PfTargetMonClsVO resultVO = pfTargetMonClsMapper.retrievePfTargetMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업목표 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfTargetMonClsList(CmmDefaultVO searchVO) throws Exception {
		return pfTargetMonClsMapper.retrievePfTargetMonClsList(searchVO);
	}

	/**
	 * 영업목표 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfTargetMonClsListCnt(CmmDefaultVO searchVO) {
		return pfTargetMonClsMapper.retrievePfTargetMonClsListCnt(searchVO);
	}

}
