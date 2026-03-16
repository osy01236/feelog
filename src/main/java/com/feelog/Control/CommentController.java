package com.feelog.Control;

import com.feelog.Service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

  @PostMapping("/comment/{id}/delete")
  public String delete(@PathVariable Long id, Principal principal){

      commentService.delete(id, principal.getName());

      return "redirect:/diary/";
    }



}
