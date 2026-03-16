package com.feelog.Service;


import com.feelog.Entity.Follow;
import com.feelog.Entity.Member;
import com.feelog.Repository.FollowRepository;
import com.feelog.Repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FollowService {
    private final FollowRepository followRepository;
    private final MemberRepository memberRepository;


    public boolean toggleFollow(Long writerId, String email) {
        Member wer = memberRepository.findByEmail(email);
        Member wing = memberRepository.findById(writerId).get();

        Follow follow1 = followRepository.findByFollowerIdAndFollowingId(wer.getId(), writerId);
        if (follow1 == null) {
            Follow follow = new Follow();
            follow.setFollowing(wing);
            follow.setFollower(wer);
            followRepository.save(follow);
            return true;
        } else {
            followRepository.delete(follow1);
            return false;
        }

    }
}