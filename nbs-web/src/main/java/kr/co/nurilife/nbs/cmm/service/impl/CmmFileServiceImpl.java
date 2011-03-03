package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cmm.service.CmmFileService;
import kr.co.nurilife.nbs.cmm.service.CmmFileVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmmFileServiceImpl.java
 * @Description : 첨부파일 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     임재현         최초생성
 * @ 2013.09.15     강민호         CSR-2013-0203 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmmFileService")
public class CmmFileServiceImpl extends EgovAbstractServiceImpl implements CmmFileService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmFileServiceImpl.class);

	/** CmmFileDAO */
	@Resource(name = "cmmFileDAO")
	private CmmFileDAO cmmFileDAO;

	/**
	 * 첨부파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmFileVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCmmFile(CmmFileVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		cmmFileDAO.insertCmmFile(vo);
		return vo.getAtchFileId();
	}

	/**
	 * 첨부파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmFileVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCmmFile(CmmFileVO vo) throws Exception {
		cmmFileDAO.updateCmmFile(vo);
	}

	/**
	 * 첨부파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmFileVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCmmFile(CmmFileVO vo) throws Exception {
		cmmFileDAO.deleteCmmFile(vo);
	}

	/**
	 * 첨부파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmFileVO
	 * @return 조회한 첨부파일
	 * @exception Exception
	 */
	@Override
	public CmmFileVO selectCmmFile(CmmFileVO vo) throws Exception {
		CmmFileVO resultVO = cmmFileDAO.selectCmmFile(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 첨부파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 첨부파일 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCmmFileList(CmmDefaultVO searchVO) throws Exception {
		return cmmFileDAO.selectCmmFileList(searchVO);
	}

	/**
	 * 첨부파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 첨부파일 총 갯수
	 * @exception
	 */
	@Override
	public int selectCmmFileListTotCnt(CmmDefaultVO searchVO) {
		return cmmFileDAO.selectCmmFileListTotCnt(searchVO);
	}

}
