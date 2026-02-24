package org.example.courseregistraion.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.courseregistraion.domain.*;
import org.example.courseregistraion.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.*;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final ProfessorRepository professorRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    private final Random random = new Random(42);

    private static final String[] LAST_NAMES = {
            "김", "이", "박", "최", "정", "강", "조", "윤", "장", "임",
            "한", "오", "서", "신", "권", "황", "안", "송", "류", "홍"
    };

    private static final String[] FIRST_NAME_PARTS1 = {
            "민", "서", "지", "예", "하", "수", "도", "현", "성", "준",
            "유", "은", "재", "승", "진", "태", "영", "우", "정", "시"
    };

    private static final String[] FIRST_NAME_PARTS2 = {
            "준", "우", "진", "현", "서", "영", "호", "빈", "아", "은",
            "율", "원", "혁", "연", "경", "찬", "수", "희", "윤", "린"
    };

    private static final String[][] DEPARTMENT_COURSES = {
            // 컴퓨터공학과
            {"프로그래밍기초", "자료구조", "알고리즘", "운영체제", "컴퓨터네트워크", "데이터베이스", "소프트웨어공학", "인공지능", "컴퓨터구조", "웹프로그래밍"},
            // 전자공학과
            {"회로이론", "전자기학", "신호및시스템", "디지털논리회로", "반도체공학", "통신공학", "제어공학", "전력전자", "마이크로프로세서", "임베디드시스템"},
            // 기계공학과
            {"정역학", "동역학", "열역학", "유체역학", "재료역학", "기계설계", "기계제작", "자동제어", "CAD/CAM", "로봇공학"},
            // 경영학과
            {"경영학원론", "회계원리", "마케팅원론", "재무관리", "인적자원관리", "경영정보시스템", "생산운영관리", "경영전략", "국제경영", "기업가정신"},
            // 경제학과
            {"미시경제학", "거시경제학", "경제수학", "계량경제학", "화폐금융론", "국제경제학", "산업조직론", "노동경제학", "재정학", "경제사"},
            // 수학과
            {"미적분학", "선형대수학", "해석학", "대수학", "확률및통계", "위상수학", "미분방정식", "수치해석", "이산수학", "정수론"},
            // 물리학과
            {"일반물리학", "역학", "전자기학기초", "양자역학", "열및통계물리", "광학", "고체물리학", "핵물리학", "물리실험", "현대물리학"},
            // 화학과
            {"일반화학", "유기화학", "무기화학", "물리화학", "분석화학", "생화학", "고분자화학", "환경화학", "화학실험", "양자화학"},
            // 생명과학과
            {"일반생물학", "세포생물학", "분자생물학", "유전학", "생태학", "미생물학", "생물화학", "발생생물학", "면역학", "신경과학"},
            // 국어국문학과
            {"한국어학개론", "한국문학개론", "현대소설론", "현대시론", "고전문학사", "국어음운론", "국어문법론", "문학비평론", "한국어교육론", "창작실습"},
            // 영어영문학과
            {"영어학개론", "영문학개론", "영어회화", "영작문", "영어음성학", "영문법", "영미소설", "영미시", "번역연습", "영어교육론"},
            // 심리학과
            {"심리학개론", "발달심리학", "사회심리학", "인지심리학", "임상심리학", "상담심리학", "심리통계", "실험심리학", "성격심리학", "산업심리학"},
            // 화학공학과
            {"화공양론", "화학공정", "반응공학", "이동현상", "공정제어", "고분자공학", "촉매공학", "생물화학공학", "에너지공학", "화공열역학"},
            // 건축학과
            {"건축학개론", "건축설계", "건축구조", "건축환경", "건축시공", "도시계획", "건축재료", "건축법규", "건축CAD", "현대건축론"},
            // 간호학과
            {"간호학개론", "기본간호학", "성인간호학", "아동간호학", "모성간호학", "정신간호학", "지역사회간호학", "간호관리학", "간호연구", "보건교육"}
    };

    private static final String[] DEPARTMENT_NAMES = {
            "컴퓨터공학과", "전자공학과", "기계공학과", "경영학과", "경제학과",
            "수학과", "물리학과", "화학과", "생명과학과", "국어국문학과",
            "영어영문학과", "심리학과", "화학공학과", "건축학과", "간호학과"
    };

    private static final LocalTime[] SLOT_STARTS = {
            LocalTime.of(9, 0), LocalTime.of(10, 30), LocalTime.of(13, 0),
            LocalTime.of(14, 30), LocalTime.of(16, 0)
    };

    @Override
    @Transactional
    public void run(String... args) {
        long start = System.currentTimeMillis();
        log.info("데이터 초기화 시작...");

        List<Department> departments = createDepartments();
        List<Professor> professors = createProfessors(departments);
        createCourses(departments, professors);
        createStudents(departments);

        long elapsed = System.currentTimeMillis() - start;
        log.info("데이터 초기화 완료! ({}ms)", elapsed);
    }

    private List<Department> createDepartments() {
        List<Department> departments = new ArrayList<>();
        for (String name : DEPARTMENT_NAMES) {
            departments.add(new Department(name));
        }
        return departmentRepository.saveAll(departments);
    }

    private List<Professor> createProfessors(List<Department> departments) {
        List<Professor> professors = new ArrayList<>();
        int nameIndex = 0;
        for (Department dept : departments) {
            int count = 7 + random.nextInt(4); // 7~10 professors per department
            for (int i = 0; i < count; i++) {
                String name = generateName(nameIndex++);
                professors.add(new Professor(name, dept));
            }
        }
        return professorRepository.saveAll(professors);
    }

    private void createCourses(List<Department> departments, List<Professor> professors) {
        List<Course> courses = new ArrayList<>();

        // Group professors by department
        Map<Long, List<Professor>> profsByDept = new HashMap<>();
        for (Professor prof : professors) {
            profsByDept.computeIfAbsent(prof.getDepartment().getId(), k -> new ArrayList<>()).add(prof);
        }

        for (int deptIdx = 0; deptIdx < departments.size(); deptIdx++) {
            Department dept = departments.get(deptIdx);
            String[] courseNames = DEPARTMENT_COURSES[deptIdx];
            List<Professor> deptProfs = profsByDept.get(dept.getId());
            String deptCode = String.format("%s%03d", getDeptPrefix(deptIdx), 0);

            for (int courseIdx = 0; courseIdx < courseNames.length; courseIdx++) {
                int sections = 3 + random.nextInt(3); // 3~5 sections per course
                for (int sec = 1; sec <= sections; sec++) {
                    String courseCode = String.format("%s%03d-%02d", getDeptPrefix(deptIdx), (courseIdx + 1) * 10, sec);
                    int credit = (courseIdx < 3) ? 3 : (2 + random.nextInt(2)); // 2 or 3 credits
                    int capacity = 30 + random.nextInt(21); // 30~50
                    Professor prof = deptProfs.get(random.nextInt(deptProfs.size()));
                    List<Schedule> schedules = generateSchedules(credit);

                    courses.add(new Course(courseNames[courseIdx], courseCode, credit, capacity, sec, dept, prof, schedules));
                }
            }
        }

        courseRepository.saveAll(courses);
        log.info("강좌 {}개 생성 완료", courses.size());
    }

    private void createStudents(List<Department> departments) {
        List<Student> batch = new ArrayList<>();
        int nameIndex = 0;
        int studentsPerDept = 10000 / departments.size(); // ~666 per dept
        int remainder = 10000 % departments.size();

        for (int deptIdx = 0; deptIdx < departments.size(); deptIdx++) {
            Department dept = departments.get(deptIdx);
            int count = studentsPerDept + (deptIdx < remainder ? 1 : 0);
            for (int i = 0; i < count; i++) {
                String name = generateName(nameIndex);
                int grade = 1 + (nameIndex % 4);
                String studentNumber = String.format("%d%04d%04d", 2021 + grade - 1, deptIdx + 1, i + 1);
                batch.add(new Student(name, studentNumber, dept, grade));
                nameIndex++;

                if (batch.size() >= 1000) {
                    studentRepository.saveAll(batch);
                    batch.clear();
                }
            }
        }
        if (!batch.isEmpty()) {
            studentRepository.saveAll(batch);
        }
        log.info("학생 {}명 생성 완료", nameIndex);
    }

    private String generateName(int index) {
        String lastName = LAST_NAMES[index % LAST_NAMES.length];
        String first1 = FIRST_NAME_PARTS1[(index / LAST_NAMES.length) % FIRST_NAME_PARTS1.length];
        String first2 = FIRST_NAME_PARTS2[(index / (LAST_NAMES.length * FIRST_NAME_PARTS1.length)) % FIRST_NAME_PARTS2.length];
        return lastName + first1 + first2;
    }

    private String getDeptPrefix(int deptIdx) {
        String[] prefixes = {"CSE", "EE", "ME", "BIZ", "ECON", "MATH", "PHY", "CHEM", "BIO", "KOR", "ENG", "PSY", "CHE", "ARCH", "NUR"};
        return prefixes[deptIdx];
    }

    private List<Schedule> generateSchedules(int credit) {
        List<Schedule> schedules = new ArrayList<>();
        DayOfWeekEnum[] days = DayOfWeekEnum.values();

        if (credit == 3) {
            // 3학점: 2일 (1.5시간 + 1.5시간)
            int day1 = random.nextInt(4); // MON~THU
            int day2 = day1 + 1;
            int slot = random.nextInt(SLOT_STARTS.length);
            LocalTime start = SLOT_STARTS[slot];
            LocalTime end = start.plusMinutes(90);
            schedules.add(new Schedule(days[day1], start, end));
            schedules.add(new Schedule(days[day2], start, end));
        } else {
            // 2학점: 1일 (1.5시간)
            int day = random.nextInt(5);
            int slot = random.nextInt(SLOT_STARTS.length);
            LocalTime start = SLOT_STARTS[slot];
            LocalTime end = start.plusMinutes(90);
            schedules.add(new Schedule(days[day], start, end));
        }
        return schedules;
    }
}
