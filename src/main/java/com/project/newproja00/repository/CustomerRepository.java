package com.project.newproja00.repository;

import com.project.newproja00.entity.Customer;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    //1.JpaRepository에서 제공해주는 findById(), findAll(), save()와 같은 메서드를 사용
    //2.아래와 같이 쿼리 메서드를 사용하여 간단한 Select 구문의 경우 사용함
    public Optional<Customer> findByUsernameAndPassword(String username, String password);

    //3.JPQL을 생성하여 사용
    @Query("select c from Customer c where c.age >=:age")
    public List<Customer> ageGreatThanEqual(int age); //끝에 age이름이 다를시 @Param으로 맞춰준다.

    //Entity 기준으로 작성함.
    //@Query("select c from Customer c where c.username=:username and c.password:=password")
    //public Optional<Customer> findByUsernameAndPassword(String username, String password);

    //Table 기준으로 작성함.
    //@Query(value="select * from Customer c where username=:username and c.password:=password", nativeQuery = true)
    //public Optional<Customer> findByUsernameAndPassword(String username, String password);

    //1.fetch = FetchType.LAZY 의 경우 고객과 리뷰의 관계에서 리뷰가 초기로드되지 않아 에러발생시 처리 방법 -> EAGER 방식으로 수정
    //2.패치조인으로 해경
    //@Query("SELECT c FROM Customer c LEFT JOIN FETCH c.reviews")
    //public List<Customer> findAllWithReviews();
    //3.엔티티그래프(EntityGraph)어노테이션으로 사용
    //@EntityGraph(attributePaths = {"reviews"})
    //@Query("SELECT c FROM Customer c")
    //List<Customer> findAllWithReviews();
}
