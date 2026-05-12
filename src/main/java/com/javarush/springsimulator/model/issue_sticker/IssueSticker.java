package com.javarush.springsimulator.model.issue_sticker;

import com.javarush.springsimulator.model.issue.Issue;
import com.javarush.springsimulator.model.sticker.Sticker;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "tbl_issue_sticker")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IssueSticker{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "issue_id")
    private Issue issue;

    @ManyToOne
    @JoinColumn(name = "sticker_id")
    private Sticker sticker;
}