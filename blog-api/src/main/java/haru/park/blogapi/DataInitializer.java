package haru.park.blogapi;

import haru.park.blogapi.entity.Category;
import haru.park.blogapi.entity.Post;
import haru.park.blogapi.entity.Tag;
import haru.park.blogapi.repository.CategoryRepository;
import haru.park.blogapi.repository.PostRepository;
import haru.park.blogapi.repository.TagRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final PostRepository postRepository;
    private final TagRepository tagRepository;

    public DataInitializer(CategoryRepository categoryRepository, PostRepository postRepository, TagRepository tagRepository) {
        this.categoryRepository = categoryRepository;
        this.postRepository = postRepository;
        this.tagRepository = tagRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0) return;

        // Parent categories
        Category domain = createParent("Domain", "domain", null);
        Category theory = createParent("Theory", "theory", null);
        Category coding = createParent("Coding", "coding", null);
        Category technology = createParent("Technology", "technology", null);
        Category dailyLife = createParent("Daily Life", "daily-life", null);

        // Domain children
        createChild("회계", "accounting", "#f59e0b", domain);
        createChild("주식", "stock", "#22c55e", domain);
        createChild("경제", "economy", "#3b82f6", domain);
        createChild("세금", "tax", "#ef4444", domain);
        createChild("부동산", "realestate", "#8b5cf6", domain);
        createChild("금융", "finance", "#06b6d4", domain);
        createChild("법", "law", "#64748b", domain);

        // Coding children
        Category js = createChild("JavaScript", "javascript", "#f7df1e", coding);
        Category java = createChild("Java", "java", "#ed8b00", coding);
        createChild("Python", "python", "#3776ab", coding);
        createChild("C#", "csharp", "#68217a", coding);
        createChild("Kotlin", "kotlin", "#7f52ff", coding);
        createChild("Oracle", "oracle", "#f80000", coding);

        // Technology children
        createChild("Git", "git", "#f05032", technology);
        createChild("AI", "ai", "#10b981", technology);
        createChild("Design-Pattern", "design-pattern", "#6366f1", technology);
        createChild("SOLID", "solid", "#8b5cf6", technology);
        Category springBoot = createChild("SpringBoot", "springboot", "#6db33f", technology);
        Category react = createChild("React", "react", "#61dafb", technology);
        createChild("Docker", "docker", "#2496ed", technology);
        Category vuejs = createChild("Vue.js", "vuejs", "#4fc08d", technology);
        createChild("Node.js", "nodejs", "#339933", technology);
        Category linux = createChild("Linux", "linux", "#fcc624", technology);
        createChild("Unity", "unity", "#000000", technology);
        createChild("Unreal", "unreal", "#313131", technology);

        // Daily Life children
        createChild("Memo", "memo", "#f59e0b", dailyLife);
        createChild("Exercise", "exercise", "#22c55e", dailyLife);
        createChild("ETC", "etc", "#94a3b8", dailyLife);
        createChild("Bible", "bible", "#8b5cf6", dailyLife);

        // Tags
        Tag tagLinux = createTag("리눅스");
        Tag tagOS = createTag("운영체제");
        Tag tagSpring = createTag("스프링");
        Tag tagJava = createTag("자바");
        Tag tagWeb = createTag("웹개발");
        Tag tagJS = createTag("자바스크립트");

        // Posts
        createPost("리눅스 개요", "linux-overview",
                "리눅스는 오픈소스 유닉스 계열 운영체제입니다. 특징과 장단점, 디렉토리 구조(/, /bin, /etc, /home, /var 등)와 각 디렉토리의 역할을 정리합니다.",
                "# 리눅스 개요\n\n리눅스는 오픈소스 유닉스 계열 운영체제입니다.\n\n## 특징\n- 오픈소스\n- 멀티태스킹\n- 멀티유저 지원\n- 높은 보안성\n\n## 디렉토리 구조\n- `/` : 루트 디렉토리\n- `/bin` : 기본 명령어\n- `/etc` : 설정 파일\n- `/home` : 사용자 홈\n- `/var` : 가변 데이터",
                linux, Set.of(tagLinux, tagOS), 320);

        createPost("Spring Boot 기술 총정리 - 각 기술이 해결하는 문제와 학습 로드맵", "spring-boot-tech-overview",
                "Spring Boot 생태계의 기술들을 '어떤 문제를 해결하는가?' 관점에서 정리합니다. 기초부터 운영까지, 각 기술의 역할과 관계를 한눈에 파악할 수 있는 로드맵입니다.",
                "# Spring Boot 기술 총정리\n\nSpring Boot 생태계의 기술들을 정리합니다.\n\n## 핵심 기술\n- Spring MVC\n- Spring Data JPA\n- Spring Security\n\n## 운영 기술\n- Spring Actuator\n- Docker\n- Kubernetes",
                springBoot, Set.of(tagSpring, tagJava), 1240);

        createPost("리눅스의 역사", "linux-history",
                "유닉스에서 시작한 리눅스의 탄생 배경, 리누스 토르발스의 커널 개발, GNU 프로젝트와의 결합, 주요 배포판의 등장과 현재까지의 발전 흐름을 정리합니다.",
                "# 리눅스의 역사\n\n## 유닉스의 탄생\n1969년 AT&T 벨 연구소에서 탄생\n\n## 리눅스 커널\n1991년 리누스 토르발스가 개발\n\n## GNU/Linux\nGNU 프로젝트와 결합하여 완전한 OS로 발전",
                linux, Set.of(tagLinux, tagOS), 450);

        createPost("스프링부트(Spring Boot)란? - 핵심 개념과 이론 총정리", "spring-boot-core",
                "Spring Boot의 정의, Spring과의 차이, 자동 설정(Auto Configuration), IoC/DI, 스프링 빈, 계층 구조(Controller-Service-Repository), AOP, 프로젝트 구조까지 Spring Boot의 핵심 이론을 정리합니다.",
                "# 스프링부트란?\n\n## Spring vs Spring Boot\nSpring Boot는 Spring의 복잡한 설정을 자동화합니다.\n\n## 핵심 개념\n- IoC/DI\n- 자동 설정\n- 스프링 빈\n\n## 계층 구조\n- Controller\n- Service\n- Repository",
                springBoot, Set.of(tagSpring, tagJava), 2100);

        createPost("BIOS와 UEFI란? - 컴퓨터 부팅의 시작", "bios-uefi",
                "BIOS와 UEFI는 컴퓨터 전원을 켰을 때 하드웨어를 초기화하고 OS를 불러오는 펌웨어입니다. BIOS에서 UEFI로의 전환, 부팅 흐름, Secure Boot, ESP까지 정리합니다.",
                "# BIOS와 UEFI\n\n## BIOS\n기본 입출력 시스템\n\n## UEFI\n통합 확장 펌웨어 인터페이스\n\n## 부팅 흐름\n전원 → POST → 부트로더 → OS",
                linux, Set.of(tagLinux, tagOS), 180);

        createPost("IntelliJ vs Maven vs Gradle - Java 빌드 시스템 완벽 정리", "intellij-build-system",
                "IntelliJ 프로젝트 생성 시 선택하는 빌드 시스템 3가지(IntelliJ, Maven, Gradle)의 개념, 차이점, 설정 파일, 의존성 관리, 빌드 명령어, 그리고 언제 무엇을 선택해야 하는지 정리합니다.",
                "# Java 빌드 시스템\n\n## Maven\nXML 기반 빌드 도구\n\n## Gradle\nGroovy/Kotlin DSL 기반\n\n## 비교\n| 항목 | Maven | Gradle |\n|------|-------|--------|\n| 설정 | XML | Groovy |",
                java, Set.of(tagJava), 890);

        createPost("자바스크립트 데이터 타입, 연산자, 제어문, 주요 문법", "javascript-data-types",
                "자바스크립트의 기본/참조 타입, 연산자, 조건문(if-switch), 반복문(for-while-forEach), 그리고 ES6+ 주요 문법을 예제와 함께 정리합니다.",
                "# 자바스크립트 기초\n\n## 데이터 타입\n- 기본: string, number, boolean\n- 참조: object, array\n\n## ES6+\n- const/let\n- 화살표 함수\n- 구조 분해",
                js, Set.of(tagJS, tagWeb), 560);

        createPost("리눅스 파일 시스템 및 디렉터리 구조", "linux-filesystem",
                "리눅스 파일 시스템(ext4, xfs, btrfs 등)의 종류와 특징, FHS 표준 디렉터리 구조, inode 개념, 파일 종류, 마운트 원리까지 정리합니다.",
                "# 리눅스 파일 시스템\n\n## 파일 시스템 종류\n- ext4\n- xfs\n- btrfs\n\n## FHS 표준\nFilesystem Hierarchy Standard",
                linux, Set.of(tagLinux, tagOS), 730);

        createPost("Spring Boot application.yml vs application.properties 완전 정리", "spring-boot-config",
                "Spring Boot의 핵심 설정 파일인 application.properties와 application.yml의 문법, 차이점, 프로파일 분리, 환경 변수 바인딩까지 실전 중심으로 정리합니다.",
                "# Spring Boot 설정 파일\n\n## properties vs yml\n- properties: key=value\n- yml: 계층형 구조\n\n## 프로파일\n- application-dev.yml\n- application-prod.yml",
                springBoot, Set.of(tagSpring, tagJava), 1560);

        createPost("리눅스 파티션(Partition)이란?", "linux-partition",
                "파티션은 하나의 디스크를 논리적으로 나누는 영역입니다. MBR/GPT 파티션 테이블, 파일시스템(ext4, xfs), swap, 마운트, fdisk/lsblk 명령어까지 정리합니다.",
                "# 리눅스 파티션\n\n## 파티션이란?\n디스크를 논리적으로 나누는 영역\n\n## MBR vs GPT\n- MBR: 최대 4개 주 파티션\n- GPT: 128개 파티션 지원",
                linux, Set.of(tagLinux, tagOS), 410);
    }

    private Category createParent(String name, String slug, String color) {
        Category c = new Category();
        c.setName(name);
        c.setSlug(slug);
        c.setColor(color);
        return categoryRepository.save(c);
    }

    private Category createChild(String name, String slug, String color, Category parent) {
        Category c = new Category();
        c.setName(name);
        c.setSlug(slug);
        c.setColor(color);
        c.setParent(parent);
        return categoryRepository.save(c);
    }

    private Tag createTag(String name) {
        Tag t = new Tag();
        t.setName(name);
        return tagRepository.save(t);
    }

    private void createPost(String title, String slug, String excerpt, String content,
                            Category category, Set<Tag> tags, int views) {
        Post p = new Post();
        p.setTitle(title);
        p.setSlug(slug);
        p.setExcerpt(excerpt);
        p.setContent(content);
        p.setCategory(category);
        p.setTags(tags);
        p.setViews(views);
        p.setStatus(Post.Status.PUBLISHED);
        p.setPublishedAt(LocalDateTime.now());
        postRepository.save(p);
    }
}
