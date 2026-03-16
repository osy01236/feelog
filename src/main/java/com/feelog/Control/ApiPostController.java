package com.feelog.Control;

import com.feelog.Dto.CommentRequestDto;
import com.feelog.Dto.CommentResponseDto;
import com.feelog.Service.CommentService;
import com.feelog.Service.DiaryLikeService;
import com.feelog.Service.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiPostController {

    private final DiaryLikeService diaryLikeService;
    private final FollowService followService;
    private final CommentService commentService;

    //댓글 저장
    @PostMapping("/comment")
    @ResponseBody
    public ResponseEntity<CommentResponseDto> writeComment(
            @RequestBody CommentRequestDto commentRequestDto,
            Principal principal){

        String email = principal.getName();
        CommentResponseDto responseDto =
                commentService.write( commentRequestDto, email);
        return ResponseEntity.ok(responseDto);

    }



    //팔로우 신청, 취소

    @PostMapping("/follow")
    @ResponseBody
    public Map<String, Object> follow(@RequestBody Map<String, Long> data, Principal principal) {
        Long memberId = data.get("id");   // 일기 작성자 id
        String email = principal.getName();

        boolean isFollow = followService.toggleFollow(memberId, email);

        Map<String, Object> result = new HashMap<>();
        result.put("isFollow", isFollow);

        return result;
    }



    // 공감 하기, 취소
    @PostMapping("/empathy")
    @ResponseBody
    public Map<String, Object> empathy(
            @RequestBody Map<String, Long> data, Principal principal){
            Long diaryId = data.get("id"); // 자바스크립트객체의 key 입력해야 value 나옴
            //로그인한 회원 가져오기
            String email = principal.getName();
            //일기id 와 로그인 계정명을 서비스에 보내 공감 증감 시키기
            boolean isLike = diaryLikeService.toggleEmpathy(diaryId, email);
            long count = diaryLikeService.getEmpathyCount(diaryId);


            Map<String, Object> result = new HashMap<>();
            result.put("isLike",isLike);
            result.put("count",count);

            return result;
    }
}


