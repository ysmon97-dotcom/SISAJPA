package com.example.sisajpa.repository;

import com.example.sisajpa.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findAllByName(String name);
    List<Member> findByName(String name);
    List<Member> findByNameIs(String name);
    List<Member> findByNameEquals(String name);

    List<Member> getByName(String name);
    List<Member> queryByName(String name);
    List<Member> readByName(String name);
    List<Member> searchByName(String name);

    List<Member> findByNameAndEmail(String name, String email);
    List<Member> findByNameOrEmail(String name, String email);
    List<Member> findByNameStartingWith(String name);
    List<Member> findByNameEndingWith(String name);
    List<Member> findByNameContaining(String name);

    List<Member> findByNameLike(String name);

    List<Member> findByAgeIsNull();
    List<Member> findByAgeIsNotNull();
    List<Member> findByAgeIs(Integer age);


    @Query("""
        SELECT m.name, m.email, COUNT(a.id) as count
                FROM Member m LEFT JOIN Article a ON a.member=m
                        GROUP BY m ORDER BY count DESC
        """)
    List<Object[]> getMemberStatsObject();
}
