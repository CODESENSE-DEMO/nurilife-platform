package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmDismissCrctService;
import kr.co.nurilife.sfa.rm.service.RmDismissCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmDismissCrctServiceImpl.java
 * @Description : 해촉 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     한승우         최초생성
 * @ 2018.07.01     한승우         CSR-2018-0675 성능 개선(인덱스 힌트 추가)
 * @ 2019.06.22     서준호         CSR-2019-0533 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmDismissCrctService")
public class RmDismissCrctServiceImpl extends EgovAbstractServiceImpl implements RmDismissCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissCrctServiceImpl.class);

	/** RmDismissCrctMapper */
	@Resource(name = "rmDismissCrctMapper")
	private RmDismissCrctMapper rmDismissCrctMapper;

	/**
	 * 해촉 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmDismissCrct(RmDismissCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmDismissCrctMapper.registRmDismissCrct(vo);
		return vo.getDismissNo();
	}

	/**
	 * 해촉 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmDismissCrct(RmDismissCrctVO vo) throws Exception {
		rmDismissCrctMapper.modifyRmDismissCrct(vo);
	}

	/**
	 * 해촉 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmDismissCrct(RmDismissCrctVO vo) throws Exception {
		rmDismissCrctMapper.removeRmDismissCrct(vo);
	}

	/**
	 * 해촉 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissCrctVO
	 * @return 조회한 해촉 정정
	 * @exception Exception
	 */
	@Override
	public RmDismissCrctVO retrieveRmDismissCrct(RmDismissCrctVO vo) throws Exception {
		RmDismissCrctVO resultVO = rmDismissCrctMapper.retrieveRmDismissCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해촉 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmDismissCrctList(CmmDefaultVO searchVO) throws Exception {
		return rmDismissCrctMapper.retrieveRmDismissCrctList(searchVO);
	}

	/**
	 * 해촉 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmDismissCrctListCnt(CmmDefaultVO searchVO) {
		return rmDismissCrctMapper.retrieveRmDismissCrctListCnt(searchVO);
	}

}
