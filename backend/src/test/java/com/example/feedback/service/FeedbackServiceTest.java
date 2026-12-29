package com.example.feedback.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FeedbackServiceTest {

    @Mock
    private FeedbackRepository repository;

    private FeedbackService service;

    @BeforeEach
    void setUp() {
        service = new FeedbackService(repository);
    }

    @Test
    void getAll_returnsFeedbackList() {
        Feedback f1 = new Feedback("Nimal Perera", "Fast service");
        f1.setId("1");
        f1.setCreatedAt(Instant.now());

        when(repository.findAllByOrderByCreatedAtDesc()).thenReturn(List.of(f1));

        List<Feedback> result = service.getAll();

        assertEquals(1, result.size());
        assertEquals("Nimal Perera", result.get(0).getName());
        verify(repository).findAllByOrderByCreatedAtDesc();
    }

    @Test
    void add_setsCreatedAtAndSavesFeedback() {
        Feedback input = new Feedback("Kamal Silva", "Good doctors");

        when(repository.save(any(Feedback.class))).thenAnswer(invocation -> {
            Feedback saved = invocation.getArgument(0);
            saved.setId("abc123");
            return saved;
        });

        Feedback result = service.add(input);

        assertNotNull(result.getId());
        assertNotNull(result.getCreatedAt());
        assertEquals("Kamal Silva", result.getName());
        verify(repository).save(input);
    }
}