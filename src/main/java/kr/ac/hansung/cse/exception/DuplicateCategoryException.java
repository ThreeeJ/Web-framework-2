package kr.ac.hansung.cse.exception;

public class DuplicateCategoryException extends RuntimeException {

    // 어떤 ID를 조회했을 때 발생했는지 기록
    private final String categoryName;

    public DuplicateCategoryException(String name) {
        super("이미 존재하는 카테고리입니다: " + name);
        this.categoryName = name;
    }

    /**
     * 예외 핸들러에서 카테고리 이름 정보를 활용할 때 사용합니다.
     * 예) 로그에 어떤 카테고리를 추가했다가 실패했는지 기록
     */
    public String getCategoryName() {
        return categoryName;
    }
}
