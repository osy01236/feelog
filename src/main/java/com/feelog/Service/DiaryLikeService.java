package com.feelog.Service;

import com.feelog.Entity.Diary;
import com.feelog.Entity.DiaryLike;
import com.feelog.Entity.Member;
import com.feelog.Repository.DiaryLikeRepository;

import com.feelog.Repository.DiaryRepository;
import com.feelog.Repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DiaryLikeService {

    private final DiaryLikeRepository diaryLikeRepository;
    private final MemberRepository memberRepository;
    private final DiaryRepository diaryRepository;


    public boolean toggleEmpathy(Long diaryId, String email) {
        //현재 로그인 한 회원과 공감 일기 조회하기
        Member member = memberRepository.findByEmail(email);
        Diary diary = diaryRepository.findById(diaryId).get();
        // 현재 회원이 공감을 추가 하는것인지 회수하는것인지 조회
        DiaryLike diaryLike = diaryLikeRepository.findByDiaryIdAndMemberId(diaryId,member.getId());
        if (diaryLike == null){ // null 이면 테이블에 없으니까공감 추가
            DiaryLike like= new DiaryLike();
            like.setDiary(diary);
            like.setMember(member);
            diaryLikeRepository.save(like);
            return true;
        }else{ //공감삭제
            diaryLikeRepository.delete(diaryLike);
            return false;
        }

}
    public long getEmpathyCount(Long diaryId) {
        return diaryLikeRepository.countByDiaryId(diaryId);
    }
}