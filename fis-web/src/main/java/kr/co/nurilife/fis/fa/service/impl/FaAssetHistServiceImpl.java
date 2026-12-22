package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaAssetHistService;
import kr.co.nurilife.fis.fa.service.FaAssetHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaAssetHistServiceImpl.java
 * @Description : 고정자산 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     한승우         최초생성
 * @ 2016.09.25     정수진         CSR-2016-0751 신규 상품 대응
 * @ 2020.11.09     최동욱         CSR-2020-0491 권한 체크 추가
 * @ 2022.01.17     조은비         CSR-2022-0094 상품 개정 반영
 * @ 2024.04.14     장혜린         CSR-2024-0105 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faAssetHistService")
public class FaAssetHistServiceImpl extends EgovAbstractServiceImpl implements FaAssetHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetHistServiceImpl.class);

	/** FaAssetHistDAO */
	@Resource(name = "faAssetHistDAO")
	private FaAssetHistDAO faAssetHistDAO;

	/**
	 * 고정자산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaAssetHist(FaAssetHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faAssetHistDAO.insertFaAssetHist(vo);
		return vo.getAssetNo();
	}

	/**
	 * 고정자산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaAssetHist(FaAssetHistVO vo) throws Exception {
		faAssetHistDAO.updateFaAssetHist(vo);
	}

	/**
	 * 고정자산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaAssetHist(FaAssetHistVO vo) throws Exception {
		faAssetHistDAO.deleteFaAssetHist(vo);
	}

	/**
	 * 고정자산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetHistVO
	 * @return 조회한 고정자산 변경이력
	 * @exception Exception
	 */
	@Override
	public FaAssetHistVO selectFaAssetHist(FaAssetHistVO vo) throws Exception {
		FaAssetHistVO resultVO = faAssetHistDAO.selectFaAssetHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고정자산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaAssetHistList(CmmDefaultVO searchVO) throws Exception {
		return faAssetHistDAO.selectFaAssetHistList(searchVO);
	}

	/**
	 * 고정자산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaAssetHistListTotCnt(CmmDefaultVO searchVO) {
		return faAssetHistDAO.selectFaAssetHistListTotCnt(searchVO);
	}

}
