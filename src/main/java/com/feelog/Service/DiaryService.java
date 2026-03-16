package com.feelog.Service;

import com.feelog.Constant.Emotion;
import com.feelog.Dto.CommentDto;
import com.feelog.Dto.DiaryDetailDto;
import com.feelog.Dto.DiaryDto;
import com.feelog.Dto.DiaryListDto;
import com.feelog.Entity.Comment;
import com.feelog.Entity.Diary;
import com.feelog.Entity.Member;
import com.feelog.Repository.DiaryRepository;
import com.feelog.Repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DiaryService {

    private final DiaryRepository diaryRepository;
    private final MemberRepository memberRepository;
    private final ModelMapper modelMapper;
    private final CommentService commentService;


    // 목록 출력할 내용 가져오기
    public Page<DiaryListDto> getDiaryList(String keyword, Emotion emotion,Pageable pageable) {

        List<Diary> diaryList = diaryRepository.searchDiary( keyword,emotion,pageable);

        List<DiaryListDto> diaryListDtos = new ArrayList<>();
        for (Diary diary : diaryList) {
            DiaryListDto dto = modelMapper.map(diary, DiaryListDto.class);
            diaryListDtos.add(dto);
        }
        return new PageImpl<>(diaryListDtos, pageable, diaryRepository.count());

    }


    public void saveDiary(DiaryDto diaryDto , String email){
        Diary diary = modelMapper.map(diaryDto, Diary.class);
        // 누가 작성했는가  현재 로그인한 계정의  객체를 테이블로 부터
        // 받아서  Member 객체를 diary의  member에 넣어줘야 한다.
        // 그러면 member안의 PK값인 id가  diary 테이블에 member_id에 저장
        Member member = memberRepository.findByEmail(email);
        diary.setMember(member);

        diary.setAllowComment(diaryDto.getAllowComment());


        diaryRepository.save(diary);
    }

    public DiaryDetailDto getDiary(Long id , String email){
        Diary diary = diaryRepository.findById(id).orElse(null);

        DiaryDetailDto diaryDetailDto
                = modelMapper.map(diary, DiaryDetailDto.class);
        diaryDetailDto.setWriterName(diary.getMember().getName());
        diaryDetailDto.setWriterId(diary.getMember().getId());
        diaryDetailDto.setWriterEmail(diary.getMember().getEmail());

        diaryDetailDto.setEmotionLabel(diary.getEmotion().getLabel());
        diaryDetailDto.setEmotionEmoji(getEmoji(diary.getEmotion()));


        //현재 로그인한 사람 정보 가져오기
        Member login = memberRepository.findByEmail(email);

        //일기 작성한 사람과 로그인한 사람이 같은 사람인가? 삭제 수정 권한
        diaryDetailDto.setMe(login.getId() == diary.getMember().getId() );

        /// 현재 일기의 댓글 전부 가져오기
        List<CommentDto> comments = commentService.getAll(diary.getId(),email);

        diaryDetailDto.setCommentDtoList(comments);

        return diaryDetailDto;

    }

    private String getEmoji(Emotion emotion){
        switch (emotion){
            case 행복: return "(❁´◡`❁)";
            case 기쁨: return "╰(*°▽°*)╯";
            case 슬픔: return "(┬┬﹏┬┬)";
            case 분노: return "(╯°□°）╯";
            case 우울: return "ಥ_ಥ";
            case 좌절: return "(⊙_⊙;)";
            case 설렘: return "(^///^)";
            case 위로: return "( ´･･)ﾉ";
            case 공포: return "Σ(っ°Д °;)っ";
            case 외로움: return "¯`(>▂<)´¯";
            case 그리움: return "ρ(*╯^╰)";
            case 감사: return "(＾Ｕ＾)ノ";
            default: return "!!";
        }
    }


    public DiaryDto getMyDiary(Long id, String name) {
    //현재 로그인한 회원 정보
        Member login = memberRepository.findByEmail(name);
        //수정하려고 하는 일기 정보
        Diary diary = diaryRepository .findById(id).orElse(null);
        if (diary.getMember().getId() != login.getId())
            return null;
        DiaryDto diaryDto = modelMapper.map(diary, DiaryDto.class);
        return  diaryDto;
    }

    public void deleteDiary(Long id) {
        diaryRepository.deleteById( id );
    }
}
