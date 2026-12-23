package com.example.companyadmin;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 수동 실행용 개발 데이터 생성기입니다.
 * common_group_code와 common_detail_code에는 INSERT하지 않습니다.
 * ./gradlew test --tests com.example.companyadmin.TestDataSeedTest 로 실행할 수 있습니다.
 */
@SpringBootTest
class TestDataSeedTest {
    private static final String SEED_MARKER = "TESTSEED-20261207-";
    private static final int USER_COUNT = 30;
    private static final int ASSET_COUNT = 80;
    private static final int PROPOSAL_COUNT = 40;

    @Autowired private JdbcTemplate jdbc;
    @Autowired private PasswordEncoder passwordEncoder;

    @Test
    void seedInterviewDemoData() {
        if (count("SELECT count(*) FROM admin_user WHERE user_number LIKE ?", SEED_MARKER + "%") > 0) {
            System.out.println("테스트 데이터 표식이 이미 있어 생성을 건너뜁니다. 중복 생성을 피하려면 테스트 DB를 초기화하세요.");
            return;
        }

        Map<String, Long> code = loadCodes();
        String password = passwordEncoder.encode("Test1234!");
        List<Long> users = createUsers(code, password);
        List<Long> assets = createAssets(code, users);
        List<Long> proposals = createProposals(code, users, assets);
        List<Long> approvals = createApprovals(code, proposals);
        createUserAssets(users, assets, approvals);
        synchronizeSequences();

        System.out.printf("테스트 데이터 생성 완료: 사용자 %d, 자산 %d, 기안 %d, 결재 %d, 보유자산 %d%n",
                users.size(), assets.size(), proposals.size(), approvals.size(), 30);
    }

    @Test
    void seedProposalDemoData() {
        Map<String, Long> code = loadCodes();

        List<Long> users = loadExistingAdminUserIds();
        List<Long> assets = createAssets(code, users);
        List<Long> proposals = createPendingProposals(code, users, assets);
        synchronizeSequences();

        System.out.printf("테스트 데이터 생성 완료: 자산 %d, 기안 %d", assets.size(), proposals.size());
    }

    private Map<String, Long> loadCodes() {
        String[] required = {"HR_TEAM", "DS_TEAM", "DEV_TEAM", "STAFF", "SENIOR", "MANAGER", "SM", "GM", "TM",
                "GEN_USR", "AST_MGR", "SYS_ADM", "SUP_ADM", "APPROVAL_WRITE", "APPROVAL_PENDING_READ",
                "APPROVAL_HISTORY_READ", "ASSET_MY_READ", "ASSET_ALL_READ", "USER_ROLE_MANAGE", "COMMON_CODE_MANAGE",
                "LAPTOP", "MONITOR", "SW", "PRINTER", "USING", "REMAIN", "REPAIR", "DISCARD", "WRNT_NONE",
                "WRNT_SIX_MONTH", "WRNT_ONE_YEAR", "WRNT_TWO_YEAR", "WRNT_THREE_YEAR", "WRNT_FIVE_YEAR",
                "ACQ", "RET", "REP", "APPROVAL_PROGRESSING", "REJECT", "APPROVAL_COMPLETE"};
        Map<String, Long> found = jdbc.query("SELECT detail_code_id, id FROM common_detail_code WHERE detail_code_id = ANY (?)",
                ps -> ps.setArray(1, ps.getConnection().createArrayOf("varchar", required)),
                rs -> {
                    Map<String, Long> result = new java.util.HashMap<>();
                    while (rs.next()) result.put(rs.getString(1), rs.getLong(2));
                    return result;
                });
        List<String> missing = java.util.Arrays.stream(required).filter(k -> !found.containsKey(k)).toList();
        if (!missing.isEmpty()) throw new IllegalStateException("CSV에서 필요한 공통 상세코드를 찾을 수 없습니다: " + missing);
        return found;
    }

    /** 기존 활성 관리자 ID를 조회합니다. */
    private List<Long> loadExistingAdminUserIds() {
        List<Long> ids = jdbc.queryForList("""
                SELECT id
                FROM admin_user
                WHERE use_yn = 'Y'
                ORDER BY id
                """, Long.class);

        if (ids.isEmpty()) {
            throw new IllegalStateException("사용 가능한 관리자가 없습니다.");
        }
        return ids;
    }

    private List<Long> createUsers(Map<String, Long> c, String password) {
        String[] departments = {"HR_TEAM", "DS_TEAM", "DEV_TEAM"};
        String[] grades = {"STAFF", "SENIOR", "MANAGER", "SM", "GM", "TM"};
        String[] roles = {"GEN_USR", "GEN_USR", "GEN_USR", "AST_MGR", "SYS_ADM", "SUP_ADM"};
        java.util.ArrayList<Long> ids = new java.util.ArrayList<>();
        for (int i = 1; i <= USER_COUNT; i++) {
            Long id = jdbc.queryForObject("""
                    INSERT INTO admin_user (user_number, name, password, use_yn, department_code_id,
                                            job_grade_code_id, auth_group_code_id, created_at, updated_at)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id
                    """, Long.class, SEED_MARKER + String.format("%03d", i), "테스트 사용자 " + String.format("%02d", i),
                    password, i == USER_COUNT ? "N" : "Y", c.get(departments[(i - 1) % departments.length]),
                    c.get(grades[(i - 1) % grades.length]), c.get(roles[(i - 1) % roles.length]), LocalDateTime.now(), LocalDateTime.now());
            ids.add(id);
            String[] grants = i <= 5 ? new String[]{"APPROVAL_WRITE", "APPROVAL_PENDING_READ", "APPROVAL_HISTORY_READ", "ASSET_MY_READ", "ASSET_ALL_READ", "USER_ROLE_MANAGE", "COMMON_CODE_MANAGE"}
                    : new String[]{"APPROVAL_WRITE", "APPROVAL_HISTORY_READ", "ASSET_MY_READ"};
            for (String grant : grants) jdbc.update("INSERT INTO admin_user_auth (admin_user_id, admin_auth_code_id) VALUES (?, ?)", id, c.get(grant));
        }
        return ids;
    }

    private List<Long> createAssets(Map<String, Long> c, List<Long> users) {
        String[] types = {"LAPTOP", "MONITOR", "SW", "PRINTER"};
        String[] statuses = {"USING", "USING", "USING", "REMAIN", "REPAIR", "DISCARD"};
        String[] warranties = {"WRNT_NONE", "WRNT_SIX_MONTH", "WRNT_ONE_YEAR", "WRNT_TWO_YEAR", "WRNT_THREE_YEAR", "WRNT_FIVE_YEAR"};
        java.util.ArrayList<Long> ids = new java.util.ArrayList<>();
        int year = LocalDate.now().getYear();
        String maxAssetNumber = jdbc.queryForObject("SELECT MAX(asset_number) FROM asset", String.class);

        int startId = Integer.parseInt(maxAssetNumber.replace("AST-"+year+"-", "")) - 20000 + 1;
        for (int i = startId; i <= startId + ASSET_COUNT; i++) {
            String status = statuses[(i - 1) % statuses.length];
            Long managerId = "USING".equals(status) ? users.get((i - 1) % 29) : null;
            Long id = jdbc.queryForObject("""
                    INSERT INTO asset (asset_number, type_code_id, model_name, manufacturer, serial_number,
                                       introduction_dt, price, status_code_id, store_name, warranty_period_code_id,
                                       manager_id, comment, created_at, updated_at)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id
                    """, Long.class, String.format("AST-%d-%05d", year, 20000 + i), c.get(types[(i - 1) % types.length]),
                    types[(i - 1) % types.length] + " 모델 " + i, new String[]{"삼성", "LG", "Apple", "Dell"}[(i - 1) % 4],
                    "TEST-SN-" + String.format("%05d", i), LocalDate.now().minusDays(i * 7L), 300000L + i * 25000L,
                    c.get(status), "테스트 구매처 " + ((i - 1) % 8 + 1), c.get(warranties[(i - 1) % warranties.length]), managerId,
                    "페이징·필터 시연용 테스트 자산", LocalDateTime.now(), LocalDateTime.now());
            ids.add(id);
        }
        return ids;
    }

    private List<Long> createPendingProposals(Map<String, Long> c, List<Long> users, List<Long> assets) {
        String[] types = {"ACQ", "RET", "REP"};
        java.util.ArrayList<Long> ids = new java.util.ArrayList<>();
        int year = LocalDate.now().getYear();
        String maxDocNumber = jdbc.queryForObject("SELECT MAX(doc_number) FROM proposal", String.class);

        int startId = Integer.parseInt(maxDocNumber.replace("AST-"+year+"-", "")) + 1;

        for (int i = startId; i <= startId + PROPOSAL_COUNT; i++) {
            Long id = jdbc.queryForObject("""
                    INSERT INTO proposal (doc_number, doc_type_code_id, proposal_admin_user_id, title, asset_id,
                                         target_completion_dt, reason, comment, created_at, updated_at)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id
                    """, Long.class, String.format("AST-%d-%05d", year, i), c.get(types[(i - 1) % types.length]),
                    users.get((i - 1) % 29), "테스트 기안 " + String.format("%02d", i), assets.get((i * 2 - 1) % assets.size()),
                    LocalDate.now().plusDays(i % 20), "테스트 조회와 결재 흐름을 위한 기안입니다.", "인터뷰 데모 데이터",
                    LocalDateTime.now().minusDays(i), LocalDateTime.now().minusDays(i));
            ids.add(id);
        }
        return ids;
    }

    private List<Long> createProposals(Map<String, Long> c, List<Long> users, List<Long> assets) {
        String[] types = {"ACQ", "RET", "REP"};
        java.util.ArrayList<Long> ids = new java.util.ArrayList<>();
        int year = LocalDate.now().getYear();
        for (int i = 1; i <= PROPOSAL_COUNT; i++) {
            Long id = jdbc.queryForObject("""
                    INSERT INTO proposal (doc_number, doc_type_code_id, proposal_admin_user_id, title, asset_id,
                                         target_completion_dt, reason, comment, created_at, updated_at)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id
                    """, Long.class, String.format("AST-%d-%05d", year, 30000 + i), c.get(types[(i - 1) % types.length]),
                    users.get((i - 1) % 29), "테스트 기안 " + String.format("%02d", i), assets.get((i * 2 - 1) % assets.size()),
                    LocalDate.now().plusDays(i % 20), "테스트 조회와 결재 흐름을 위한 기안입니다.", "인터뷰 데모 데이터",
                    LocalDateTime.now().minusDays(i), LocalDateTime.now().minusDays(i));
            ids.add(id);
        }
        return ids;
    }

    private List<Long> createApprovals(Map<String, Long> c, List<Long> proposals) {
        String[] statuses = {"APPROVAL_PROGRESSING", "REJECT", "APPROVAL_COMPLETE"};
        java.util.ArrayList<Long> ids = new java.util.ArrayList<>();
        for (int i = 0; i < proposals.size(); i++) {
            Long id = jdbc.queryForObject("""
                    INSERT INTO proposal_approval (proposal_id, approval_status_code_id, created_at, updated_at)
                    VALUES (?, ?, ?, ?) RETURNING id
                    """, Long.class, proposals.get(i), c.get(statuses[i % statuses.length]),
                    LocalDateTime.now().minusDays(i), LocalDateTime.now().minusDays(i));
            ids.add(id);
        }
        return ids;
    }

    private void createUserAssets(List<Long> users, List<Long> assets, List<Long> approvals) {
        for (int i = 0; i < 30; i++) {
            jdbc.update("INSERT INTO admin_user_asset (admin_user_id, proposal_approval_id, asset_id) VALUES (?, ?, ?)",
                    users.get(i), approvals.get(i), assets.get(i));
        }
    }

    private void synchronizeSequences() {
        int year = LocalDate.now().getYear();
        upsertSequence("asset_seq", "ASSET_" + year, 20000 + ASSET_COUNT);
        upsertSequence("proposal_seq", "Proposal_" + year, 30000 + PROPOSAL_COUNT);
    }

    private void upsertSequence(String table, String key, int current) {
        jdbc.update("INSERT INTO " + table + " (seq_key, current_number, modified_dt) VALUES (?, ?, ?) " +
                        "ON CONFLICT (seq_key) DO UPDATE SET current_number = GREATEST(" + table + ".current_number, EXCLUDED.current_number), modified_dt = EXCLUDED.modified_dt",
                key, current, LocalDateTime.now());
    }

    private int count(String sql, Object... args) {
        Integer result = jdbc.queryForObject(sql, Integer.class, args);
        return result == null ? 0 : result;
    }
}
