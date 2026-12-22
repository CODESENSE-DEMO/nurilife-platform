package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmDismissReconService;
import kr.co.nurilife.sfa.rm.service.RmDismissReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmDismissReconServiceImpl.java
 * @Description : 해촉 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     박지영         최초생성
 * @ 2016.12.10     강민호         CSR-2016-0769 성능 개선(인덱스 힌트 추가)
 * @ 2017.12.21     서준호         CSR-2017-0605 개인정보 마스킹 적용
 * @ 2019.03.05     조은비         CSR-2019-0847 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmDismissReconService")
public class RmDismissReconServiceImpl extends EgovAbstractServiceImpl implements RmDismissReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissReconServiceImpl.class);

	/** RmDismissReconMapper */
	@Resource(name = "rmDismissReconMapper")
	private RmDismissReconMapper rmDismissReconMapper;

	/**
	 * 해촉 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmDismissRecon(RmDismissReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmDismissReconMapper.registRmDismissRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 해촉 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmDismissRecon(RmDismissReconVO vo) throws Exception {
		rmDismissReconMapper.modifyRmDismissRecon(vo);
	}

	/**
	 * 해촉 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmDismissRecon(RmDismissReconVO vo) throws Exception {
		rmDismissReconMapper.removeRmDismissRecon(vo);
	}

	/**
	 * 해촉 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissReconVO
	 * @return 조회한 해촉 대사
	 * @exception Exception
	 */
	@Override
	public RmDismissReconVO retrieveRmDismissRecon(RmDismissReconVO vo) throws Exception {
		RmDismissReconVO resultVO = rmDismissReconMapper.retrieveRmDismissRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해촉 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmDismissReconList(CmmDefaultVO searchVO) throws Exception {
		return rmDismissReconMapper.retrieveRmDismissReconList(searchVO);
	}

	/**
	 * 해촉 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmDismissReconListCnt(CmmDefaultVO searchVO) {
		return rmDismissReconMapper.retrieveRmDismissReconListCnt(searchVO);
	}

}
