package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsDacMonClsService;
import kr.co.nurilife.fis.rs.service.RsDacMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsDacMonClsServiceImpl.java
 * @Description : 이연신계약비 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     장혜린         최초생성
 * @ 2024.04.25     권혁진         CSR-2024-0376 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsDacMonClsService")
public class RsDacMonClsServiceImpl extends EgovAbstractServiceImpl implements RsDacMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacMonClsServiceImpl.class);

	/** RsDacMonClsDAO */
	@Resource(name = "rsDacMonClsDAO")
	private RsDacMonClsDAO rsDacMonClsDAO;

	/**
	 * 이연신계약비 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsDacMonClsDAO.insertRsDacMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 이연신계약비 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		rsDacMonClsDAO.updateRsDacMonCls(vo);
	}

	/**
	 * 이연신계약비 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		rsDacMonClsDAO.deleteRsDacMonCls(vo);
	}

	/**
	 * 이연신계약비 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacMonClsVO
	 * @return 조회한 이연신계약비 월마감
	 * @exception Exception
	 */
	@Override
	public RsDacMonClsVO selectRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		RsDacMonClsVO resultVO = rsDacMonClsDAO.selectRsDacMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이연신계약비 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsDacMonClsList(CmmDefaultVO searchVO) throws Exception {
		return rsDacMonClsDAO.selectRsDacMonClsList(searchVO);
	}

	/**
	 * 이연신계약비 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsDacMonClsListTotCnt(CmmDefaultVO searchVO) {
		return rsDacMonClsDAO.selectRsDacMonClsListTotCnt(searchVO);
	}

}
