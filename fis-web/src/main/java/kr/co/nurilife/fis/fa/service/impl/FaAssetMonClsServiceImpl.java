package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaAssetMonClsService;
import kr.co.nurilife.fis.fa.service.FaAssetMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaAssetMonClsServiceImpl.java
 * @Description : 고정자산 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     권혁진         최초생성
 * @ 2013.12.10     임재현         CSR-2013-0482 불필요 로그 정리
 * @ 2015.05.03     서준호         CSR-2015-0079 신규 상품 대응
 * @ 2018.08.01     최동욱         CSR-2018-0620 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faAssetMonClsService")
public class FaAssetMonClsServiceImpl extends EgovAbstractServiceImpl implements FaAssetMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetMonClsServiceImpl.class);

	/** FaAssetMonClsDAO */
	@Resource(name = "faAssetMonClsDAO")
	private FaAssetMonClsDAO faAssetMonClsDAO;

	/**
	 * 고정자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faAssetMonClsDAO.insertFaAssetMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 고정자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		faAssetMonClsDAO.updateFaAssetMonCls(vo);
	}

	/**
	 * 고정자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		faAssetMonClsDAO.deleteFaAssetMonCls(vo);
	}

	/**
	 * 고정자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetMonClsVO
	 * @return 조회한 고정자산 월마감
	 * @exception Exception
	 */
	@Override
	public FaAssetMonClsVO selectFaAssetMonCls(FaAssetMonClsVO vo) throws Exception {
		FaAssetMonClsVO resultVO = faAssetMonClsDAO.selectFaAssetMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고정자산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaAssetMonClsList(CmmDefaultVO searchVO) throws Exception {
		return faAssetMonClsDAO.selectFaAssetMonClsList(searchVO);
	}

	/**
	 * 고정자산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaAssetMonClsListTotCnt(CmmDefaultVO searchVO) {
		return faAssetMonClsDAO.selectFaAssetMonClsListTotCnt(searchVO);
	}

}
