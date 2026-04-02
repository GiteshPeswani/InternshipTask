package com.tp.tp.Repository;

import com.tp.tp.Model.InternApplicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface InternApplicantRepository extends JpaRepository<InternApplicant,Long> {

}
