package com.main.resporitry;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.main.model.pojo;
@Repository
public interface jpadao extends JpaRepository<pojo, String>
{
	 pojo findByEmail(String email); 
}
