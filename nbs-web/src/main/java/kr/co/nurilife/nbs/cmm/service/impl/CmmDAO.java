package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CmmDAO.java
 * @Description : 공통 DAO (공통코드, 채번, 동적조회)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 * @ 2012.05.14     이정민        청약 통합조회용 동적 SQL(selectDynamicList) 추가
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
@Repository("cmmDAO")
public class CmmDAO extends EgovAbstractMapper {

	/**
	 * 코드그룹의 상세코드 목록
	 */
	public List<Map<String, Object>> selectCodeDetailList(String codeId) throws Exception {
		return selectList("cmmDAO.selectCodeDetailList", codeId);
	}

	/**
	 * 코드명 조회
	 */
	public String selectCodeNm(String codeId, String code) throws Exception {
		Map<String, String> param = new HashMap<String, String>();
		param.put("codeId", codeId);
		param.put("code", code);
		return (String) selectOne("cmmDAO.selectCodeNm", param);
	}

	/**
	 * 채번 (PREFIX + YYYYMMDD + 일련번호 4자리)
	 */
	public String selectNextNo(String prefix, String tableNm, String columnNm) throws Exception {
		Map<String, String> param = new HashMap<String, String>();
		param.put("prefix", prefix);
		param.put("tableNm", tableNm);
		param.put("columnNm", columnNm);
		return (String) selectOne("cmmDAO.selectNextNo", param);
	}

	/**
	 * 동적 SQL 조회 (청약 통합조회 화면 전용)
	 * @param sql WHERE 절까지 완성된 SELECT 문
	 */
	public List<Map<String, Object>> selectDynamicList(String sql) throws Exception {
		Map<String, String> param = new HashMap<String, String>();
		param.put("sql", sql);
		return selectList("cmmDAO.selectDynamicList", param);
	}
}
