package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdBannerHistService;
import kr.co.nurilife.cpt.bd.service.BdBannerHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdBannerHistServiceImpl.java
 * @Description : 배너 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     박지영         최초생성
 * @ 2023.09.12     서준호         CSR-2023-0533 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdBannerHistService")
public class BdBannerHistServiceImpl extends EgovAbstractServiceImpl implements BdBannerHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerHistServiceImpl.class);

	/** BdBannerHistMapper */
	@Resource(name = "bdBannerHistMapper")
	private BdBannerHistMapper bdBannerHistMapper;

	/**
	 * 배너 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdBannerHist(BdBannerHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdBannerHistMapper.registBdBannerHist(vo);
		return vo.getBannerNo();
	}

	/**
	 * 배너 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdBannerHist(BdBannerHistVO vo) throws Exception {
		bdBannerHistMapper.modifyBdBannerHist(vo);
	}

	/**
	 * 배너 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdBannerHist(BdBannerHistVO vo) throws Exception {
		bdBannerHistMapper.removeBdBannerHist(vo);
	}

	/**
	 * 배너 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerHistVO
	 * @return 조회한 배너 변경이력
	 * @exception Exception
	 */
	@Override
	public BdBannerHistVO retrieveBdBannerHist(BdBannerHistVO vo) throws Exception {
		BdBannerHistVO resultVO = bdBannerHistMapper.retrieveBdBannerHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배너 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdBannerHistList(CmmDefaultVO searchVO) throws Exception {
		return bdBannerHistMapper.retrieveBdBannerHistList(searchVO);
	}

	/**
	 * 배너 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdBannerHistListCnt(CmmDefaultVO searchVO) {
		return bdBannerHistMapper.retrieveBdBannerHistListCnt(searchVO);
	}

}
