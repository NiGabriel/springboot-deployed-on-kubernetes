package com.gear.bookmarker.api;

import com.gear.bookmarker.domain.Bookmark;
import com.gear.bookmarker.domain.BookmarkRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.hamcrest.CoreMatchers;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class BookmarkControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    BookmarkRepository bookmarkRepository;

    private List<Bookmark> bookmarks;

    @BeforeEach
    void setup() {
        bookmarkRepository.deleteAllInBatch();
        bookmarks = new ArrayList<>();
        bookmarks.add(new Bookmark(null, "Google", "https://google.com", null));
        bookmarkRepository.saveAll(bookmarks);
    }

    @Test
    void shouldGetBookmarks() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/bookmarks"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.totalElements", CoreMatchers.equalTo(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.totalPages", CoreMatchers.equalTo(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.currentPage", CoreMatchers.equalTo(1)))
                .andExpect(MockMvcResultMatchers.jsonPath(("$.isFirst"), CoreMatchers.equalTo(true)))
                .andExpect(MockMvcResultMatchers.jsonPath(("$.isLast"), CoreMatchers.equalTo(true)))
                .andExpect(MockMvcResultMatchers.jsonPath(("$.hasNext"), CoreMatchers.equalTo(false)))
                .andExpect(MockMvcResultMatchers.jsonPath(("$.hasPrevious"), CoreMatchers.equalTo(false)))

        ;
    }
}
