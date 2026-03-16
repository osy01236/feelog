package com.feelog.Repository;

import com.feelog.Entity.Follow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {

    Follow findByid(Long id);

    Follow findByFollowerIdAndFollowingId(Long followerId, Long followingId);
}
