package com.gear.bookmarker.api;

import com.gear.bookmarker.domain.BookmarkDTO;
import com.gear.bookmarker.domain.BookmarkService;
import com.gear.bookmarker.domain.BookmarksDTO;
import com.gear.bookmarker.domain.CreateBookmarkRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/bookmarks")
@RequiredArgsConstructor
public class BookmarkController {
    private final BookmarkService bookmarkService;

    @GetMapping
    public BookmarksDTO getBookmarks(@RequestParam(name = "page", defaultValue = "1") Integer page,
                                     @RequestParam(name = "query", defaultValue = "") String query) {
        if(query == null || query.trim().length() == 0){
            return bookmarkService.getBookmarks(page);
        }
        return bookmarkService.searchBookmarks(query, page);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public BookmarkDTO createBookmark(@RequestBody @Valid CreateBookmarkRequest request) {
        System.out.println("POST /api/bookmarks HIT");
        return bookmarkService.createBookmark(request);
    }
}
