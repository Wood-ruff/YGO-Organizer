package com.ygo.organizer.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ygo.organizer.entities.Binder;

public interface BinderRepo extends JpaRepository<Binder,Long>{

    List<Binder> findByName(String name);
}
